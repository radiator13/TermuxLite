package com.termux.terminal;

import junit.framework.TestCase;

public class ByteQueueTest extends TestCase {

	private static void assertArrayEquals(byte[] expected, byte[] actual) {
		if (expected.length != actual.length) {
			fail("Difference array length");
		}
		for (int i = 0; i < expected.length; i++) {
			if (expected[i] != actual[i]) {
				fail("Inequals at index=" + i + ", expected=" + (int) expected[i] + ", actual=" + (int) actual[i]);
			}
		}
	}

	public void testCompleteWrites() throws Exception {
		ByteQueue q = new ByteQueue(10);
		assertTrue(q.write(new byte[]{1, 2, 3}, 0, 3));

		byte[] arr = new byte[10];
		assertEquals(3, q.read(arr, true));
		assertArrayEquals(new byte[]{1, 2, 3}, new byte[]{arr[0], arr[1], arr[2]});

		assertTrue(q.write(new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 0, 10));
		assertEquals(10, q.read(arr, true));
		assertArrayEquals(new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, arr);
	}

	public void testQueueWraparound() throws Exception {
		ByteQueue q = new ByteQueue(10);

		byte[] origArray = new byte[]{1, 2, 3, 4, 5, 6};
		byte[] readArray = new byte[origArray.length];
		for (int i = 0; i < 20; i++) {
			q.write(origArray, 0, origArray.length);
			assertEquals(origArray.length, q.read(readArray, true));
			assertArrayEquals(origArray, readArray);
		}
	}

	public void testWriteNotesClosing() throws Exception {
		ByteQueue q = new ByteQueue(10);
		q.close();
		assertFalse(q.write(new byte[]{1, 2, 3}, 0, 3));
	}

	public void testReadNonBlocking() throws Exception {
		ByteQueue q = new ByteQueue(10);
		assertEquals(0, q.read(new byte[128], false));
	}

	public void testGrowableLargeWriteWithWraparound() throws Exception {
		ByteQueue q = new ByteQueue(8, true);
		// Advance mHead past 0 and wrap around before growing.
		byte[] seed = new byte[]{10, 11, 12, 13, 14, 15};
		assertTrue(q.write(seed, 0, seed.length));
		byte[] tmp = new byte[4];
		assertEquals(4, q.read(tmp, false));
		assertArrayEquals(new byte[]{10, 11, 12, 13}, tmp);

		// Write 100 KB in one call while 2 wrapped bytes remain in the queue.
		byte[] large = new byte[100 * 1024];
		for (int i = 0; i < large.length; i++) {
			large[i] = (byte) (i & 0x7F);
		}
		assertTrue(q.write(large, 0, large.length));

		byte[] expected = new byte[2 + large.length];
		expected[0] = 14;
		expected[1] = 15;
		System.arraycopy(large, 0, expected, 2, large.length);

		byte[] actual = new byte[expected.length];
		int readTotal = 0;
		byte[] chunk = new byte[4096];
		while (readTotal < actual.length) {
			int n = q.read(chunk, false);
			assertTrue(n > 0);
			System.arraycopy(chunk, 0, actual, readTotal, n);
			readTotal += n;
		}
		assertEquals(0, q.read(chunk, false));
		assertArrayEquals(expected, actual);
	}

}

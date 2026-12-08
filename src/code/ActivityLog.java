// Class: ActivityLog.java
// Description: Manages and records the pet's actions. Uses node-based linked list.
// Source: Nectir AI helped with skeleton code for the ActivityLog 
// Source: w3schools on Java StringBuilder

package code;

public class ActivityLog {
	private static class Node {
		private String message;
		private Node next;

		private Node(String message) {
			this.message = message;
			this.next = null;
		}
	}

	private Node head;
	private int size;
	private final int maxSize;

	public ActivityLog(int maxSize) {
		this.maxSize = maxSize;
		this.head = null;
		this.size = 0;
	}

	public void addEntry(String message) {
		Node newNode = new Node(message);
		newNode.next = head;
		head = newNode;
		size++;

		if (size > maxSize) {
			trimOldest();
		}
	}

	private void trimOldest() {
		if(head == null) {
			return;
		}

		if(head.next == null) { 
			head = null;
			size--;
			return;
		}

		Node current = head;
		while (current.next.next != null) {
			current = current.next;
		}

		current.next = null;
			size--;
		}

		public boolean isEmpty() {
			return size == 0;
		}

		public int getSize() {
			return size;
		}
		
		// toString
		@Override
		public String toString() {
			StringBuilder stringbuilder = new StringBuilder();
			Node current = head;

			while (current != null) {
				stringbuilder.append(current.message).append("\n");
				current = current.next;
			}
			return stringbuilder.toString();
	}
}

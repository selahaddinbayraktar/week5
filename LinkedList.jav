package pack61;

public class Node {
	
	
	String data;
	
	Node next;

	
	public Node(String data) {
		this.data = data;
		next=null;
	}

	package pack61;

public class LinkedList {

	Node head;
	Node tail ;
	
	public LinkedList() {
		head = null;
		tail = null;
	}


		public void addFront(Node newNode) {
			if(head==null) {
				head = newNode ;
				tail = newNode ;
			}
			else {
				newNode.next= head ;
				head = newNode ;
			}
		}

		public void addLast(Node newNode) {
			
			if(tail==null) {
				newNode = head;
				newNode = tail;
			}
			else {
				tail.next = newNode;
				tail = newNode;
			}
		}

		
		public void traverse() {
			Node temp;
			temp=head;
			
			while(temp != null) {
				System.out.println(temp.data);
				temp=temp.next ;
			}
		}
}
package pack61;

public class Test {

	public static void main(String[] args) {
		
		 
		
		
		Node c1 = new Node("Turkey");
		Node c2 = new Node("Georgia");
		Node c3 = new Node("Algeria");
		Node c4 = new Node ("Portugal");
		
		LinkedList ll = new LinkedList();
		ll.addFront(c1);
		ll.addLast(c2);
		ll.addLast(c3);
		ll.addLast(c4);
		ll.traverse();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//Student sample1 = new Student(61,1967,"Sello");
		//Student sample2 = new Student(17,1461,"Jairventur");
		//Student sample3 = new Student(24,2024,"Ekler");
		
		//Node node1 = new Node(sample1);
		//Node node2 = new Node(sample2);
		//Node node3 = new Node(sample3);
		//node1.next = node2;
		//node2.next = node3;

		//temp=node1;
		
		//while(temp != null) {
			//System.out.println(temp.student);
			//temp=temp.next ;
		}
	
		
		
		//System.out.println(node1);
		//System.out.println(node1.next);
		//System.out.println(node2);
		//System.out.println(node2.next);
		//System.out.println(node3);
		
		
	}
	


}

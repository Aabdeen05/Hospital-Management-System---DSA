package DSA;



public class StackReAddmition {
	
	private Node top;
	private int size;
	StackReAddmition(){
		
		this.top = null;
		this.size = 0;
	}
	
	public void push(Patient patient) {
		Node newNode = new Node(patient);
		newNode.next = top;
		top = newNode;
		size++;
	}
	
	
	public void pop() {
		
		if(isEmpty()) {
			System.out.println("the stack is empty");
		}else {
			Node Pnode = top;
			top = top.next;
			size--;
		System.out.println(Pnode.patient.id + Pnode.patient.name + Pnode.patient.age + Pnode.patient.ailment);
		}
	}
	
	public boolean isEmpty() {
		if(size == 0) {
			return true;
		}else {
			return false;
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("the Stack is empty");
		}else {
			System.out.println(top.patient.id + top.patient.name + top.patient.age + top.patient.ailment);
		}
	}
	
	public void displayS(){
		if(isEmpty()) {
			System.out.println("cant display because the Stack is empty");
		}else {
		Node cur = top;
		while(cur != null) {
			System.out.println(cur.patient.id + cur.patient.name + cur.patient.age + cur.patient.ailment);
			cur = cur.next;
		}
	}
	}
	
	class Node {
       Patient patient;
        Node next;

        Node(Patient patient) {
        	  this.patient = patient;
            this.next = null;  
        }
    }

	
}

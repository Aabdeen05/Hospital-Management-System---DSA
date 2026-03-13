package DSA;

public class QueueAppointments{
	   
	    private Node front, rear;
	    private int size;

	   
	    QueueAppointments() {
	        this.front = null;  
	        this.rear = null;  
	        this.size = 0;      
	    }
    	
	    public void enqueue(Patient patient) {
	        Node newNode = new Node(patient);
	        
	        if (front == null) {
	            front = newNode;
	            rear = newNode;
	        } else {
	            rear.next = newNode;
	            rear = newNode;
	        }

	       
	        size++;
	    }

    
    public void dequeue() {
    	if(isEmpty()) {
    		System.out.println("the Queue is empty");
    	}else {
    		  System.out.println("The patient " + front.patient.name + " removed from the queue");
    		front = front.next;
    		size--;
    	}
    	
    }
    
    public boolean isEmpty() {
    	if(size == 0) {
    		return true;
    	}else {
    		return false;
    	}
    }
    
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("The queue is empty.");
            
        }else {
        Node current = front;
        while (current != null) {
        	System.out.println( current.patient.id + current.patient.name +current.patient.age + current.patient.ailment);
            current = current.next;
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

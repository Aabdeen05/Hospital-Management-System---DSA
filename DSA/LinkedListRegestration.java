
package DSA;


import java.util.ArrayList;
import java.util.List;

class Patient {

	String name;
	int id;
	int age;
	String ailment;

	public Patient(int id, String name, int age, String ailment) {
		this.name = name;
		this.id = id;
		this.age = age;
		this.ailment = ailment;
	}
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getAilment() {
		return ailment;
	}
	
	public String toString() {
		return id + " | " + name + " | " + age + " | " + ailment;
	}
	
}

public class LinkedListRegestration {

	Node head;
	Node tail;

	LinkedListRegestration() {
		this.head = null;
		this.tail = null;

	}

	public void add(Patient patient) {
		Node newNode = new Node(patient);
		if (head == null) {
			head = newNode;
			tail = newNode;
		} else {

			tail.ref = newNode;
			tail = newNode;
		}
	}

	public void removeDis(int id, boolean discharge) {
	    if (head == null) {
	        System.out.println("The list is empty");
	        return;
	    }
	    Node currentP = head;
	    Node previousP = null;
	    while (currentP != null) {
	        if (currentP.patient.id == id && discharge) {
	            System.out.println("The patient " + currentP.patient.name + " is discharged");
	            if (previousP == null) {
	                head = currentP.ref;

	                if (head == null) {
	                    tail = null;
	                }
	            }
	            else {
	                previousP.ref = currentP.ref;

	                if (currentP == tail) {
	                    tail = previousP;
	                }
	            }
	            return;
	        }
	        previousP = currentP;
	        currentP = currentP.ref;
	    }
	    System.out.println("Patient not found.");
	}

	public boolean searchPatient(int id) {

		Node current = head;
		if (current == null) {
			System.out.println("there is no patients");
			return false;
		} else {
			while (current != null) {
				if (current.patient.id == id) {
					System.out.println(current.patient.name + current.patient.age + current.patient.ailment);
					return true;

				}
				current = current.ref;
			}
		}

		return false;
	}

	public void display() {
		if (head == null) {
			System.out.println("list is empty");
		} else {
			Node current = head;
			while (current != null) {
				System.out.println(current.patient.id + current.patient.name + current.patient.age + current.patient.ailment);
				current = current.ref;
			}
		}
	}

	public void sortID() {
		if (head == null) {
			System.out.println("List is empty");
			return;
		}

		Node current;
		Node nextN;
		Patient patientD;

		Node end = null;

		while (end != head) {
			current = head;

			while (current.ref != end) {
				nextN = current.ref;

				if (current.patient.id > nextN.patient.id) {

					patientD = current.patient;
					current.patient = nextN.patient;
					nextN.patient = patientD;
				}

				current = current.ref;
			}

			end = current;
		}
		
	}

	public int[] arrAges() {
	  
	    int size = 0;
	    Node current = head;
	    while (current != null) {
	        size++;
	        current = current.ref;
	    }
	    
	    
	    int[] ages = new int[size];
	    
	     current = head;
	     int index = 0;
	     while(current != null){
	    	 ages[index] = current.patient.age;
	    			index++;
	    		 current = current.ref;	 
	     }
	     return ages;

	}

	public static void mergeSort(int[] arrAges ,int F,int L) {
		if(F < L) {
		int mid = (F + L) / 2;
		mergeSort(arrAges , F,mid);
		mergeSort(arrAges , mid + 1,L);
		merge(arrAges , F,mid,L);
	}
	}
	public static void merge(int[] arrAges, int F, int mid, int L) {
	    int[] array = new int[L - F + 1];

	    int left = F, right = mid + 1, index = 0;

	    while (left <= mid && right <= L) {
	        if (arrAges[left] <= arrAges[right]) {
	            array[index++] = arrAges[left++];
	        } else {
	            array[index++] = arrAges[right++];
	        }
	    }

	    while (left <= mid) {
	        array[index++] = arrAges[left++];
	    }

	    while (right <= L) {
	        array[index++] = arrAges[right++];
	    }

	    for (int i = 0; i < array.length; i++) {
	        arrAges[F + i] = array[i];
	    }
	}
	
	public List<Patient> getAllPatients() {
	    List<Patient> list = new ArrayList<>();
	    Node current = head;

	    while (current != null) {
	        list.add(current.patient);
	        current = current.ref;
	    }

	    return list;
	}

	
	
	
	

	class Node {

		Patient patient;
		Node ref;

		public Node(Patient patient) {
			this.patient = patient;
			this.ref = null;
		}

	}

}

package DSA;
class Employee {

	int id;                   
    String name;             
    String department;        
   

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        
    }
}
class BSTNode {
	Employee employee;        
    BSTNode left;         
    BSTNode right;        
    
    public BSTNode(Employee employee) {
       this.employee = employee; 
        this.left = null;  
        this.right = null;   
    }
}

public class BSTManagementEmployee {
    private BSTNode root;
	
	  public void insertEmp(int id, String name, String department) {
		 
	       Employee employee = new Employee(id, name, department);
	       BSTNode newNode = new BSTNode(employee);   
        if (root == null) {
	            root = newNode;
	            return;
	        }
        BSTNode current = root;
        BSTNode parent = null;
      while (current != null) {
	           parent = current;
	            if (id < current.employee.id) {
	                current = current.left ;
	            } else if (id > current.employee.id) {
	                current = current.right;
	            } else {
	                System.out.println("Duplicate id: " + id + " id is exist");
	                return;
	            }       
	        }
      if (id < parent.employee.id) {
          parent.left = newNode;
      } else {
          parent.right = newNode;
      }
     
	}
	
	  public boolean searchById(int id) {
		    BSTNode current = root; 

		    while (current != null) {
		        if (id == current.employee.id) {
		         
		            System.out.println("Employee Found: ID = " + current.employee.id 
		                + ", Name = " + current.employee.name 
		                + ", Department = " + current.employee.department);
		            return true;
		        } else if (id < current.employee.id) {
		            current = current.left; 
		        } else {
		            current = current.right; 
		        }
		    }

		    System.out.println("Employee with ID " + id + " not found.");
		    return false;
		}
	 
	  public void DisplayInOrder() {
		    DisplayInOrder(root);
		}
	
	  public void DisplayInOrder(BSTNode node) {
		  if(root == null) {
			  System.out.println("tree is empty");
		  }else if (node != null) {
	            DisplayInOrder(node.left);
	            System.out.println("ID: " + node.employee.id + ", Name: " + node.employee.name + ", Department: " + node.employee.department);
	            DisplayInOrder(node.right);
	        }
	        
	    }
	  
	




}

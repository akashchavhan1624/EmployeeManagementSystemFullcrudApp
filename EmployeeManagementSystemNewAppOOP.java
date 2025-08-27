import java.util.*;
class Employee{
	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private int experience;
	
	Employee(int empId, String empName, String designation, double salary,int experience){
		this.empId=empId;	
		this.empName=empName;
		this.designation=designation;
		this.salary=salary;
		this.experience=experience;
	}
	public void setEmpId(int empId){
		this.empId=empId;
	}
	public int getEmpId(){return empId;}
	
	public void setEmpName(String empName){
		this.empName=empName;
	}
	public String getEmpName(){return empName;}
	
	public void setDesignation(String designation){
		this.designation=designation;
	}
	public String getDesignation(){return designation;}
	
	public void setSalary(double salary){
		this.salary=salary;
	}
	public double getSalary(){return salary;}

	public void setExperience(int experience){
		this.experience=experience;
	}
	public int getExperience(){return experience;}
}
public class EmployeeManagementSystemNewAppOOP{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many Employee details will store");
		int n=sc.nextInt();
		Employee e[] = new Employee[n];
		int count=0;
		do{
			System.out.println("------Employee Menu-----");
			System.out.println("1.Add new Employee");
			System.out.println("2.Display All Employee");
			System.out.println("3.Search Employee By ID");
			System.out.println("4.Update Employee Designation and salary by ID");
			System.out.println("5.Delete Employee Record By ID");
			System.out.println("6.Display  Employee with experience more than 5 year");
			System.out.println("7.Display Employee with salary grater than 50000");
			System.out.println("8.Find the Employee with highest salary");
			System.out.println("9.Sort Employee by salary in descending order");
			System.out.println("10.Cont Total number of Employee per designation");
			System.out.println("11.Enter To Exit Program");
			System.out.println("--------------------------------------------------");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
		
			switch(choice){
				case 1:
					if(count>=n){
						System.out.println("You can't add Employee! Limit is reached");
					}
					else{
						System.out.println("Enter employee ID");
						int id=sc.nextInt();
						
						sc.nextLine();
						System.out.println("Enter name of employee");
						String name=sc.nextLine();
						
						System.out.println("Enter designation of employee eg.'Manager,Developer etc'");
						String role=sc.nextLine();
			
						System.out.println("Enter salary of employee ");
						double sal=sc.nextDouble();
						sc.nextLine();
		
						System.out.println("Enter experience of employee");
						int exp=sc.nextInt();
						
						e[count]=new Employee(id,name,role,sal,exp);
						count++;
						System.out.println("--------------------------------------------");
					}
				break;
				case 2:
					System.out.println("Display All Employee Details");
					System.out.println();
					for(int i=0; i<count; i++){
						System.out.println("Employee ID --> "+e[i].getEmpId()+
									"\nEmployee Name --> "+e[i].getEmpName()+
									"\nEmployee Designation --> "+e[i].getDesignation()+
									"\nEmployee Salary --> "+e[i].getSalary()+
									"\nEmployee Experience --> "+e[i].getExperience());
						System.out.println("-----------------------------------------------");
					}
				break;
				case 3:
					System.out.println("Enter Search ID");
					int sid=sc.nextInt();
					boolean found=false;
					for(int i=0; i<count; i++){
						if(e[i].getEmpId()==sid){
							System.out.println("Employee ID --> "+e[i].getEmpId()+
									"\nEmployee Name --> "+e[i].getEmpName()+
									"\nEmployee Designation --> "+e[i].getDesignation()+
									"\nEmployee Salary --> "+e[i].getSalary()+
									"\nEmployee Experience --> "+e[i].getExperience());
							System.out.println("-----------------------------------------------");
							found=true;
							break;
						}
					}
					if(!found) System.out.println("Employee not found");
					break;
				case 4: 
					System.out.println("Enter Search ID");
					int skey=sc.nextInt();
					boolean flag=false;
					for(int i=0; i<count; i++){
						if(e[i].getEmpId()==skey){
							System.out.println("Enter new Designation");
							String des=sc.nextLine();
							sc.nextLine();
							e[i].setDesignation(des);

							System.out.println("Enter new Salary");
							
							double newSal=sc.nextDouble();
							e[i].setSalary(newSal);
							flag=true;
							break;
						}
					}
					if(!flag){
						System.out.println("Employee not found");
					}	
					else{
						System.out.println("Data Updated Succesfully");
					}
				break;
				case 5: 
					System.out.println("Enter Search ID For delete record");
					int searchId=sc.nextInt();
					boolean delete=false;
					for(int i=0; i<count; i++){
						if(searchId==e[i].getEmpId()){
							for(int j=i; j<count-1; j++){
								e[j]=e[j+1];
							}
							e[count-1]=null;
							count--;
							delete=true;
							break;
						}
					}	
					if(delete){
						System.out.println("Employee record deleted successfully!");
					}	
					else{
						System.out.println("Employee not found");
					}
				break;
				
				case 6:
    					System.out.println("Employees with experience more than 5 years:");
    					boolean foundExp = false;
    					for(int i=0; i<count; i++){
        					if(e[i].getExperience() > 5){
            						System.out.println("ID: " + e[i].getEmpId() +
                               			", Name: " + e[i].getEmpName() +
                              	 		", Designation: " + e[i].getDesignation() +
                               			", Salary: " + e[i].getSalary() +
                               			", Experience: " + e[i].getExperience());
            						foundExp = true;
        					}
						
    					}
					System.out.println("-----------------------------");
    					if(!foundExp){
        					System.out.println("No employee found with more than 5 years of experience.");
    					}
    					break;
				case 7:
    					System.out.println("Employees with salary greater than 50,000:");
    					boolean foundSal = false;
    					for(int i=0; i<count; i++){
        				if(e[i].getSalary() > 50000){
            					System.out.println("ID: " + e[i].getEmpId() +
                               			", Name: " + e[i].getEmpName() +
                               			", Designation: " + e[i].getDesignation() +
                               			", Salary: " + e[i].getSalary());
            						foundSal = true;
        				}
    				}
    				if(!foundSal){
        				System.out.println("No employee found with salary greater than 50,000.");
    				}
    				break;
				case 8:
    					if(count == 0){
        					System.out.println("No employees available.");
    					} 
					else {
        					Employee highest = e[0];
        					for(int i=1; i<count; i++){
            						if(e[i].getSalary() > highest.getSalary()){
                						highest = e[i];
            						}
        					}
        			System.out.println("Employee with highest salary:");
        			System.out.println("ID: " + highest.getEmpId() +
                           			", Name: " + highest.getEmpName() +
                           			", Designation: " + highest.getDesignation() +
                           			", Salary: " + highest.getSalary() +
                           			", Experience: " + highest.getExperience());
    					}
   				 break;
				 case 9:
    					for(int i=0; i<count-1; i++){
        					for(int j=i+1; j<count; j++){
            						if(e[i].getSalary() < e[j].getSalary()){ 
                						Employee temp = e[i];
               	 					e[i] = e[j];
                						e[j] = temp;
           						}
        					}
    					}
   					System.out.println("Employees sorted by salary (descending):");
    					for(int i=0; i<count; i++){
        					System.out.println("ID: " + e[i].getEmpId() +
                           					", Name: " + e[i].getEmpName() +
                           					", Designation: " + e[i].getDesignation() +
                           					", Salary: " + e[i].getSalary());
    					}
    				break;
				case 10:
   					System.out.println("Employee count per designation:");
					for(int i=0; i<count; i++){
        					int c = 1;
       					if(e[i] != null){
            						for(int j=i+1; j<count; j++){
                						if(e[j] != null && e[i].getDesignation().equals(e[j].getDesignation())){
                    							c++;
                    							e[j] = null;
                						}
           						}
            						System.out.println(e[i].getDesignation() + " --> " + c);
       	 				}
    					}
    					break;
				case 11:
					System.out.println("Exiting... Thank you!");
					return;

			}
		}while(true);
	}
}
import java.util.List;
import java.util.Scanner;

public class StudentDriver {

	public static void main(String[] args) {
		StudentService service = new StudentService();
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to My School");
		
		boolean flag = true;
		while (flag) {
			System.out.println("Enter 1 to Registration a student :");
			System.out.println("Enter 2 to update a Student :");
			System.out.println("Enter 3 to fetch all Student :");
			System.out.println("Enter 4 to delete a Student :");
			System.out.println("Enter 5 to Exit :");
			
			System.out.println("Enter your choice :");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter Student id :");
				int id = sc.nextInt();
				System.out.println("Enter Student name :");
				String name = sc.next();
				System.out.println("Enter Student age :");
				int age = sc.nextInt();
				System.out.println("Enter Student email :");
				String email = sc.next();
				System.out.println("Enter Blood Group :");
				String blood = sc.next();
				
				Student st = new Student();
				st.setId(id);
				st.setName(name);
				st.setAge(age);
				st.setEmail(email);
				st.setBlood_group(blood);
				int save = service.save(st);
				
				if (save != 0) {
					System.out.println("Student Registration Done!!!!!!");
				} else {
					System.out.println("Student Registration Failed!!");
				}
				break;
				
			case 2:
				boolean value = true;
				while (value) {
					System.out.println("\nEnter the 1 to Update the Name :");
					System.out.println("Enter the 2 to upadte the Age :");
					System.out.println("Enter the 3 to Update the Email :");
					System.out.println("Enter the 4 to Update the Blood Group :");
					System.out.println("Enter the 5 to Exit :");
					
					System.out.println("Enter your choice :");
					int ch = sc.nextInt();
					
					switch (ch) {
					case 1:
						System.out.println("Enter the id be Update :");
						int updateidname = sc.nextInt();
						System.out.println("Enter the Name to be Update :");
						String updatename = sc.next();
						int updatenm = service.updateName(updateidname, updatename);
						if (updatenm != 0) {
							System.out.println("Update Done!!!");
						} else {
							System.out.println("Update Failed!!!");
						}
						break;
						
					case 2: 
						System.out.println("Enter the id be Update :");
						int updateidage = sc.nextInt();
						System.out.println("Enter the age to be Update :");
						int updateage = sc.nextInt();
						int updateag = service.updateAge(updateidage, updateage);
						if (updateag != 0) {
							System.out.println("Update Done!!!");
						} else {
							System.out.println("Update Failed!!!");
						}
						break;
						
					case 3: 
						System.out.println("Enter the id be Update :");
						int updateidmail = sc.nextInt();
						System.out.println("Enter the New Email to be Update :");
						String updatemail = sc.next();
						int updatemail1 = service.updateEmail(updateidmail, updatemail);
						if (updatemail1 != 0) {
							System.out.println("Update Done!!!");
						} else {
							System.out.println("Update Failed!!!");
						}
						break;
						
					case 4: 
						System.out.println("Enter the id be Update :");
						int updateidbg = sc.nextInt();
						System.out.println("Enter the New Blood Group to be Update :");
						String updatebg = sc.next();
						int updatebg1 = service.updateBloodGroup(updateidbg, updatebg);
						if (updatebg1 != 0) {
							System.out.println("Update Done!!!");
						} else {
							System.out.println("Update Failed!!!");
						}
						break;
						
					case 5:
						System.out.println("Thank you ");
	                    System.exit(0);
						break;
					default:
						System.out.println("Invalid choice ");
						break;
					}
				}
				break;
				
				
			case 3:
				boolean data = true;
				
				while (data) {
					System.out.println("\nEnter your choice :");
					System.out.println("Enter 1 to Fetch tha all data :");
					System.out.println("Enter 2 to Fetch data by ID :");
					System.out.println("Enter 3 to Fetch data  by Name :");
					System.out.println("Enter 4 to Fetch data by Age :");
					System.out.println("Enter 5 to Fetch data by Email :");
					System.out.println("Enter 6 to Fetch data by Blood Group :");
					System.out.println("Enter 7 to Fetch data by Assending order :");
					System.out.println("Enter 8 to Fetch data by Desc :");
					System.out.println("Enter 9 to exit :");
					
					int ch1 = sc.nextInt();
					
					switch (ch1) {
					case 1:
						List<Student> list = service.fetchAll();
						if (list != null) {
							for (Student student : list) {
								System.out.println(student);
							}
							System.out.println("No Student Available !!!");
						}
						break;
						
					case 2:
					    System.out.println("Enter the Id :");
					    int fid = sc.nextInt();

					    Student st1 = service.getStudentById(fid);

					    if (st1 != null) {
					        System.out.println(st1);
					    } else {
					        System.out.println("No Student Available !!!");
					    }
					    break;
					    
					case 3:
						System.out.println("Enter the Name :");
						String fname = sc.next();
						
						Student st2 = service.getStudentByName(fname);
						
						if (st2 != null) {
							System.out.println(st2);
						} else {
							System.out.println("No Student Available !!!");
						}
						break;
						
					case 4:
						System.out.println("Enter the Age :");
						int fage = sc.nextInt();
						
						Student st3 = service.getStudentByAge(fage);
						
						if (st3 != null) {
							System.out.println(st3);
						} else {
							System.out.println("No Student Available !!!");
						}
						break;
						
					case 5:
						System.out.println("Enter the Email :");
						String fmail = sc.next();
						
						Student st4 = service.getStudentByName(fmail);
						
						if (st4 != null) {
							System.out.println(st4);
						} else {
							System.out.println("No Student Available !!!");
						}
						break;
						
					case 6:
						System.out.println("Enter the Blood Grouop :");
						String fbg = sc.next();
						
						Student st5 = service.getStudentBybg(fbg);
						
						if (st5 != null) {
							System.out.println(st5);
						} else {
							System.out.println("No Student Available !!!");
						}
						break;
						
					case 7:
					    boolean dataAsc = true;

					    while (dataAsc) {
					        System.out.println("\n--- SORT STUDENTS Asc Order ---");
					        System.out.println("1. ID ASC");
					        System.out.println("2. NAME ASC");					       
					        System.out.println("3. AGE ASC");
					        System.out.println("4. EMAIL ASC");
					        System.out.println("5. BLOOD GROUP ASC");
					        System.out.println("6. EXIT");

					        int asc = sc.nextInt();
					        List<Student> listasc = null;

					        switch (asc) {
					            case 1: list = service.fetchByIdAsc(); break;
					            case 2: list = service.fetchByNameAsc(); break;
					            case 3: list = service.fetchByAgeAsc(); break;
					            case 4: list = service.fetchByEmailAsc(); break;
					            case 5: list = service.fetchByBloodGroupAsc(); break;

					            case 6:
					                data = false;
					                continue;

					            default:
					                System.out.println("Invalid Choice");
					                continue;
					        }

					        if (list == null || list.isEmpty()) {
					            System.out.println("No Student Available !!!");
					        } else {
					            for (Student s : list) {
					                System.out.println(s);
					            }
					        }
					    }
					    break;
						
					case 8:
					    boolean dataDsc = true;

					    while (dataDsc) {
					        System.out.println("\n--- SORT STUDENTS DESC ORDER ---");
					        System.out.println("1. ID DESC");
					        System.out.println("2. NAME DESC");
					        System.out.println("3. AGE DESC");
					        System.out.println("4. EMAIL DESC");
					        System.out.println("5. BLOOD GROUP DESC");
					        System.out.println("6. EXIT");

					        int ch1dsc = sc.nextInt();
					        List<Student> listdsc = null;

					        switch (ch1dsc) {
					            case 1: list = service.fetchByIdDesc(); break;
					            case 2: list = service.fetchByNameDesc(); break;
					            case 3: list = service.fetchByAgeDesc(); break;
					            case 4: list = service.fetchByEmailDesc(); break;
					            case 5: list = service.fetchByBloodGroupDesc(); break;

					            case 6:
					                data = false;
					                continue;

					            default:
					                System.out.println("Invalid Choice");
					                continue;
					        }

					        if (list == null || list.isEmpty()) {
					            System.out.println("No Student Available !!!");
					        } else {
					            for (Student s : list) {
					                System.out.println(s);
					            }
					        }
					    }
					    break;
						
					case 9:
						System.out.println("Thank You !!");
						System.exit(0);
						break;
						
					default:
						System.out.println("Invalid Choice Please try again !!!!");
						break;
					}
				}
				break;
				
			case 4:
				System.out.println("Enter the id to be deleted");
				int deleteid = sc.nextInt();
				int delete = service.delete(deleteid);
				if (delete != 0) {
					System.out.println("Data Deleted");
				} else {
					System.out.println("Data Not deleted");
				}
				break;
				
			case 5: 
				System.out.println("Thank You");
				System.exit(0);
				break;
				
				default:
					System.out.println("Invalid choice ");
					break;
			}

		}
	}

}

package MiniUserManagement;

import java.util.Scanner;

import Model.Role;
import Model.User;
import Service.UserService;

public class UserMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		UserService userService = new UserService();

		while (true) {

			System.out.println("\n===== USER MANAGEMENT SYSTEM =====");

			System.out.println("1. Register");
			System.out.println("2. Login");
			System.out.println("3. View Users");
			System.out.println("4. Update User");
			System.out.println("5. Delete User");
			System.out.println("6. Exit");

			System.out.print("Choose Option: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:

				System.out.print("Enter ID: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Email: ");
				String email = sc.nextLine();

				System.out.print("Enter Password: ");
				String password = sc.nextLine();

				System.out.print("Enter Role (ADMIN/USER): ");
				String roleInput = sc.nextLine();

				Role role = Role.valueOf(roleInput.toUpperCase());

				User user = new User(id, name, email, password, role);

				userService.registerUser(user);

				break;

			case 2:

				System.out.print("Enter Email: ");
				String loginEmail = sc.nextLine();

				System.out.print("Enter Password: ");
				String loginPassword = sc.nextLine();

				User loggedInUser = userService.login(loginEmail, loginPassword);

				if (loggedInUser != null) {
					System.out.println("Login Successful!");
					System.out.println(loggedInUser);
				} else {
					System.out.println("Invalid Credentials!");
				}

				break;

			case 3:

				userService.getAllUsers();

				break;

			case 4:

				System.out.print("Enter User ID: ");
				int updateId = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter New Name: ");
				String newName = sc.nextLine();

				System.out.print("Enter New Email: ");
				String newEmail = sc.nextLine();

				userService.updateUser(updateId, newName, newEmail);

				break;

			case 5:

				System.out.print("Enter User ID: ");
				int deleteId = sc.nextInt();

				userService.deleteUser(deleteId);

				break;

			case 6:

				System.out.println("Exiting...");
				System.exit(0);

			default:

				System.out.println("Invalid Option!");
			}

		}
	}
}

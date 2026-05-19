import java.util.ArrayList;
import java.util.List;

public class UserService {

        @SuppressWarnings("FieldMayBeFinal")
	private List<User> users = new ArrayList<>();

	// Register User
	public void registerUser(User user) {
		for (User u : users) {
			if (u.getEmail().equalsIgnoreCase(user.getEmail())) {
				System.out.println("User email already exists!!");
				return;
			}
		}

		users.add(user);
		System.out.println("User registered successfully...");
	}

	// Login
	public User login(String email, String password) {

		for (User user : users) {

			if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {

				return user;
			}
		}

		return null;
	}

	// view All users
	public void getAllUsers() {
		if (users.isEmpty()) {
			System.out.println("No users found..");
			return;
		}

		for (User user : users) {
			System.out.println(user);
		}
	}

	// Update User
	public void updateUser(int id, String newName, String newEmail) {
		for (User updateUser : users) {
			if (updateUser.getId() == id) {
				updateUser.setName(newName);
				updateUser.setEmail(newEmail);
				System.out.println("User Updated Successfully!");
				return;
			}
		}
		System.out.println("User not found.");
	}

	// delete user
	public void deleteUser(int id) {
		User removeUser = null;

		for (User user : users) {
			if (user.getId() == id) {
				removeUser = user;
				break;
			}
		}

		if (removeUser != null) {
			users.remove(removeUser);
			System.out.println("User removed successfully....");
		} else {
			System.out.println("User not found.");
		}
	}   
}
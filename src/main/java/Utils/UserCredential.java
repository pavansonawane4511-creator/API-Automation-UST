package Utils;

public class UserCredential {

	private String serviceName;
	private String userName;
	private String password;

	public UserCredential(String userName, String password) {
		super();
		this.userName = userName;
		this.password = password;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "UserCredential [serviceName=" + serviceName + ", userName=" + userName + "]";
	}

}
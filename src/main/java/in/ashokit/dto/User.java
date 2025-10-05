package in.ashokit.dto;

public class User {

	private Integer userId;
	private String userName;
	private String email;
	private String pswd;
	private String gender;
	private Long mobNo;

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPswd() {
		return pswd;
	}

	public void setPswd(String pswd) {
		this.pswd = pswd;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Long getMobNo() {
		return mobNo;
	}

	public void setMobNo(Long mobNo) {
		this.mobNo = mobNo;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", email=" + email + ", pswd=" + pswd + ", gender="
				+ gender + ", mobNo=" + mobNo + "]";
	}

	public User(Integer userId, String userName, String email, String pswd, String gender, Long mobNo) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.pswd = pswd;
		this.gender = gender;
		this.mobNo = mobNo;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}

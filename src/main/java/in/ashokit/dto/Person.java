package in.ashokit.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {

	private Integer personId;
	private String personName;
	private String gender;
	private Long phnno;
	private Date dob;	
}

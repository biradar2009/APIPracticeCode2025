package Createuserwithlombok;

import groovy.transform.builder.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//pojo with lombok

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Userlombok {
	
	
	private String name;
	private String email;
	private String gender;
	private String status;

}


package deserializationetcall;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Lombokclass {
	
	@JsonInclude(Include.NON_NULL)
	private Integer id;
	private String name;
	
	private String email;
	private String gender;
	
	private String status;

}

package vn.iotstar.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Doi tuong tra ve chung cho tat ca API
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Response {

	private Boolean status;

	private String message;

	private Object body;
}

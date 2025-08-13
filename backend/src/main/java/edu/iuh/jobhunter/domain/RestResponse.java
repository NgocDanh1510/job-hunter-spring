package edu.iuh.jobhunter.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RestResponse<T> {
    private int statusCode;
    private String error;

    // message có thể là String hoặc ArrayList
    private Object message;
    private T data;

}

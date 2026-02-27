package clients;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ApiConst {

    POST("/api/createAccount"),
    DELETE("/api/deleteAccount");

    public final String apiConst;

}

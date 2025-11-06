package com.github.next.program3.sql.tablasql;

public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getNick() {
        return username;
    }

    public String getPassword() {
        return password;
    }

	@Override
	public String toString() {
		return "User [" + username + ", " + password + "]";
	}
    
    
}

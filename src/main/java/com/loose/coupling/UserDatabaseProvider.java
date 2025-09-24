package com.loose.coupling;
public class UserDatabaseProvider implements UserDataProvider{
    @Override
    public String getUserDetails()
    {
        // directly access database from here
        return "User Details From Database";
    }
}

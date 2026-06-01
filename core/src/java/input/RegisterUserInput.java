package input;

import model.User;

public interface RegisterUserInput {

    User registerUser(String email,String password);
}

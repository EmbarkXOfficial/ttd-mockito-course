package argumentcaptor;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceArgumentCaptorTest {

    @Mock
    Database database;

    @InjectMocks
    Service service;

    @Captor
    ArgumentCaptor<User> argumentCaptor;


    @Test
    public void queryDatabase() {
        User user = new User(1, "test", 23);
        Mockito.doReturn(user).when(database).getUser(1);
        service.updateUser(1, 70);
        //ArgumentCaptor<User> argumentCaptor = ArgumentCaptor.forClass(User.class);
        Mockito.verify(database).saveUser(argumentCaptor.capture());
        User userArgument = argumentCaptor.getValue();
        Assertions.assertTrue(userArgument.getUserName().equals("test"));
    }


}

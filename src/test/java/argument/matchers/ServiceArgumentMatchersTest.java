package argument.matchers;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceArgumentMatchersTest {

    @Mock
    Database database;

    @InjectMocks
    Service service;


    @Test
    public void queryDatabase() {
        Mockito.doReturn("").when(database).getUserNameFromDatabase(Mockito.anyInt());
        Assertions.assertEquals("",service.getUserName(3));
        Mockito.verify(database).getUserNameFromDatabase(Mockito.anyInt());
    }

    @Test
    public void updateTest(){
        Mockito.doReturn(true).when(database).saveUser(Mockito.any(User.class));
        Assertions.assertTrue(database.saveUser(new User(1,"test",23)));
        Assertions.assertTrue(database.saveUser(new User(12,"test",223)));
    }

    //Things to remember
    @Test
    public void queryDatabaseRemember(){
        Mockito.doReturn("test").when(database).getUserName(Mockito.eq("firstname"),Mockito.anyString());
        Assertions.assertEquals("test",service.getUserFromService("firstname","name"));
        Mockito.verify(database).getUserName(Mockito.anyString(),Mockito.anyString());
    }


}

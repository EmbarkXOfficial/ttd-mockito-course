package spy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceSpyTest {

    @InjectMocks
    Service service;

    @Spy
    Database database;

    @Test
    public void queryDatabase() {
        //Database database = Mockito.mock(Database.class);
        //Mockito.doReturn("").when(database).getUserNameFromDatabase(Mockito.anyInt());

        Database database = new Database();
        Service service = new Service(database);
        Assertions.assertEquals("Demo name", service.getUserName(3));
        Mockito.verify(database).getUserNameFromDatabase(Mockito.anyInt());
    }

    @Test
    public void spyDemoTest() {
        //Database database = Mockito.spy(new Database());
        Mockito.doReturn(33).when(database).getUserAge(Mockito.anyInt());
        //Service service = new Service(database);
        Assertions.assertEquals("Demo name33", service.getUserNameAndAge(3));
        Mockito.verify(database).getUserNameFromDatabase(Mockito.anyInt());
    }
}

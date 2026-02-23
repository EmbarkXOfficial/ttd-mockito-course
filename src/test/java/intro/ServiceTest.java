package intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class ServiceTest {

    @Mock
    Database database;

    @BeforeEach
    public void init(){
         MockitoAnnotations.openMocks(this);
    }

    @Test
    public void queryDatabase(){
        //Database database = new Database();

        Mockito.doReturn(true).when(database).isAvailable();
        Service service = new Service(database);

        Assertions.assertTrue(service.checkAvailability());
    }

}

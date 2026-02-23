package intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

public class ServiceInjectMockTest {

    @Mock
    Database database;

    @InjectMocks
    Service service;

    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
        //service = new Service(database);
    }

    @Test
    public void queryDatabase() {
        //Database database = new Database();

        Mockito.doReturn(true).when(database).isAvailable();

        Assertions.assertTrue(service.checkAvailability());
    }

}

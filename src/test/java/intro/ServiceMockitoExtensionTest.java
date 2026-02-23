package intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceMockitoExtensionTest {

    @Mock
    Database database;

    @InjectMocks
    Service service;

    @Test
    public void queryDatabase() {
        //Database database = new Database();

        Mockito.doReturn(true).when(database).isAvailable();

        Assertions.assertTrue(service.checkAvailability());
    }

}

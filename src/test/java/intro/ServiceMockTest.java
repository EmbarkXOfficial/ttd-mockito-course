package intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

public class ServiceMockTest {

    @Test
    public void queryDatabase() {
        Database database = Mockito.mock(Database.class);
        Service service = new Service(database);

        Mockito.doReturn(true).when(database).isAvailable();
        Assertions.assertTrue(service.checkAvailability());
    }

}

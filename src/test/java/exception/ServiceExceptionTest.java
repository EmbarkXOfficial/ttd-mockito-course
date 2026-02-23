package exception;

import exceptions.Database;
import exceptions.DatabaseException;
import exceptions.Service;
import exceptions.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceExceptionTest {

    @Mock
    Database database;

    @InjectMocks
    Service service;

    /*
    1. when...thenThrow() --> non-void
    2. doThrow....when() --> void

    * */

    @Test
    public void queryDatabaseMockNonVoidException() throws DatabaseException {

        Mockito.when(database.getUser(100)).thenThrow(DatabaseException.class);
        Assertions.assertThrows(DatabaseException.class, () -> service.updateUser(100, 33));

    }

    @Test
    public void queryDatabaseMockVoidException() throws DatabaseException {

        User user = new User(1, "test", 33);
        Mockito.doThrow(DatabaseException.class).when(database).saveUser(user);
        Assertions.assertThrows(DatabaseException.class, () -> service.addUser(user));

    }
}

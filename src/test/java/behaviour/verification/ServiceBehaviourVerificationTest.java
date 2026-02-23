package behaviour.verification;

import behaviour.verfication.Database;
import behaviour.verfication.Service;
import behaviour.verfication.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ServiceBehaviourVerificationTest {

    @Mock
    Database database;

    @InjectMocks
    Service service;

    // Normal behaviour verification
    @Test
    public void queryDatabase() {
        Mockito.doReturn("").when(database).getUserNameFromDatabase(0);
        //Mockito.when(database.isAvailable()).thenReturn(true);

        Assertions.assertEquals("",service.getUserName(0));
        Mockito.verify(database).getUserNameFromDatabase(0);
    }

    // Verifying number of interactions
    @Test
    public void queryDatabaseNumberOfInteractions(){
        // Syntax : Mockito.verify(mock, times).method-name(argument);
        Mockito.doReturn("test").when(database).getUserNameFromDatabase(1);
        Assertions.assertEquals("test",service.getUserName(1));
        Assertions.assertEquals("test",service.getUserName(1));
        Mockito.verify(database, Mockito.times(2)).getUserNameFromDatabase(1);
    }

    @Test
    public void queryDatabaseNumberOfInteractionsMore(){
        Mockito.doReturn("test").when(database).getUserNameFromDatabase(1);
        Assertions.assertEquals("test",service.getUserName(1));
        //Mockito.verify(database,Mockito.atLeast(2)).getUserNameFromDatabase(1);
        //Mockito.verify(database,Mockito.atMost(1)).getUserNameFromDatabase(1);
        //Mockito.verify(database,Mockito.atMostOnce()).getUserNameFromDatabase(1);
        Mockito.verify(database,Mockito.atLeastOnce()).getUserNameFromDatabase(1);
    }

    @Test
    public void queryDatabaseVerifyInteractionNotOccurred(){
        //Mockito.doReturn("test").when(database).getUserNameFromDatabase(1);
        //Assertions.assertEquals("test",service.getUserName(1));
        Mockito.verify(database,Mockito.never()).getUserNameFromDatabase(1);
    }

    @Test
    public void queryDatabaseVerifyNoInteraction(){
        service.updateUser(0,33);
        Mockito.verifyNoInteractions(database);
    }

    @Test
    public void queryDatabaseVerifyNoMoreInteraction(){
        User user = new User(1,"test",33);
        Mockito.doReturn(user).when(database).getUser(1);
        service.updateUser(1,33);
        Mockito.verify(database).getUser(1);
        Mockito.verifyNoMoreInteractions(database);
    }

    @Test
    public void queryDatabaseVerifyOrderOfInteraction(){
        User user = new User(1,"test",33);
        Mockito.doReturn(user).when(database).getUser(1);
        service.updateUser(1,33);
        /*Mockito.verify(database).saveUser(user);
        Mockito.verify(database).getUser(1);*/

        InOrder inOrder = Mockito.inOrder(database);
        inOrder.verify(database).saveUser(user);
        inOrder.verify(database).getUser(1);
    }




}

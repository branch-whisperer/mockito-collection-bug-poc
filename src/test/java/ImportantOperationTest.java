import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class ImportantOperationTest {

    @Mock
    private ImportantService importantService;
    @InjectMocks
    private ImportantOperation importantOperation;

    @Test
    void thisTestShouldPassButDoesnt() {
        int firstInput = 2;
        given(importantService.isAcceptableHierarchicalInput(firstInput, new ArrayList<>()))
            .willReturn(true);

        boolean result = importantOperation.areInputsOkFails(List.of(firstInput));

        assert(result);
        then(importantService).should().isAcceptableHierarchicalInput(firstInput, new ArrayList<>());
    }
  
    @Test
    void thisTestPassesBecauseOfWorkaround() {
        int firstInput = 2;
        given(importantService.isAcceptableHierarchicalInput(firstInput, new ArrayList<>()))
            .willReturn(true);

        boolean result = importantOperation.areInputsOkDirtyWorkaround(List.of(firstInput));

        assert(result);
        then(importantService).should().isAcceptableHierarchicalInput(firstInput, new ArrayList<>());
    }

}
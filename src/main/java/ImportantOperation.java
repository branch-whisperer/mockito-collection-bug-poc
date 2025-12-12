import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;

public class ImportantOperation {
    private final ImportantService importantService;

    public ImportantOperation(ImportantService importantService) {
        this.importantService = importantService;
    }

    public boolean areInputsOkFails(SequencedCollection<Integer> inputs) {
        List<Integer> previousInputs = new ArrayList<>();
        for (Integer anInput : inputs) {
            if (!importantService.isAcceptableHierarchicalInput(anInput, previousInputs))
                return false;
            previousInputs.add(anInput);
        }
        return true;
    }

    public boolean areInputsOkDirtyWorkaround(SequencedCollection<Integer> inputs) {
        List<Integer> previousInputs = new ArrayList<>();
        for (Integer anInput : inputs) {
            if (!importantService.isAcceptableHierarchicalInput(anInput, new ArrayList<>(previousInputs)))
                return false;
            previousInputs.add(anInput);
        }
        return true;
    }

}

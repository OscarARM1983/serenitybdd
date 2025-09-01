package starter.tasks.addtransaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.questions.GetTransactionInfo;

public class CheckNewTransactionWasAdded implements Task {

    //private final String transactionAmount;
    //private final String transactionDescription;

    public CheckNewTransactionWasAdded() {
        //this.transactionAmount = transactionAmount;
        //this.transactionDescription = transactionDescription;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Ensure.that(GetTransactionInfo.getDescription())
                        .contains("testing description"),
                Ensure.that(GetTransactionInfo.getAmount()).contains("500")
        );
    }
}

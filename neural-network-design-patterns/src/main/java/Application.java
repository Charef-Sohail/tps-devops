import com.enset.activation.ActivationAdapter;
import com.enset.activation.OldActivationFunction;
import com.enset.activation.Sigmoid;
import com.enset.aspects.SecurityContext;
import com.enset.builder.NeuralNetworkBuilder;
import com.enset.core.NeuralNetwork;
import com.enset.observer.Dashboard;

import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("1. CONSTRUCTION DU RÉSEAU (Builder + Decorator + Adapter + Observer)");
        System.out.println("==========================================");

        // Architecture Fig. 11.1 : 3 entrées -> 5 cachés (Normalisation + Dropout 20%) -> 2 sorties (Adapter)
        NeuralNetwork nn = new NeuralNetworkBuilder()
                .withDefaultActivation(new Sigmoid())
                .withDefaultBias(0.2)
                .addInputLayer(3)
                .addHiddenLayer(5, true, 0.2)
                .addOutputLayer(2, new ActivationAdapter(new OldActivationFunction()))
                .addObserver(new Dashboard())
                .build();

        double[] input = {0.5, 0.8, 0.2};

        System.out.println("\n==========================================");
        System.out.println("2. TEST STATE : PRÉDICTION AVANT ENTRAÎNEMENT");
        System.out.println("==========================================");
        try {
            nn.predict(input);
        } catch (Exception e) {
            System.out.println("Exception attendue : " + e.getMessage());
        }

        System.out.println("\n==========================================");
        System.out.println("3. TEST AOP SÉCURITÉ : TRAIN SANS DROITS ADMIN");
        System.out.println("==========================================");
        try {
            nn.train();
        } catch (Exception e) {
            System.out.println("Exception attendue : " + e.getMessage());
        }

        System.out.println("\n==========================================");
        System.out.println("4. AUTHENTIFICATION ADMIN + TRAIN + PREDICT");
        System.out.println("==========================================");
        SecurityContext.authenticate("admin", "1234", "ADMIN");
        nn.train();

        double[] output = nn.predict(input);
        System.out.println("Entrée X : " + Arrays.toString(input));
        System.out.println("Sortie Y : " + Arrays.toString(output));

        System.out.println("\n==========================================");
        System.out.println("5. TEST PROTOTYPE (DEEP COPY) + FIT()");
        System.out.println("==========================================");
        NeuralNetwork clonedNn = nn.clone();
        clonedNn.subscribe(new Dashboard());
        clonedNn.fit(); // Passage direct CONSTRUCTION -> TRAINED
        double[] clonedOutput = clonedNn.predict(input);
        System.out.println("Sortie Y (Clone) : " + Arrays.toString(clonedOutput));
    }
}
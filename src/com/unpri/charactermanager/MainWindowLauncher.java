
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;
import java.util.ArrayList;

public class MainWindowLauncher {

    public static void main(String[] args) {

        ArrayList<Character> characters = new ArrayList<>();

        characters.add(
                new Character("Aragorn", CharacterType.WARRIOR, 8)
        );

        characters.add(
                new Character("Gandalf", CharacterType.MAGE, 10)
        );

        characters.add(
                new Character("Legolas", CharacterType.ARCHER, 6)
        );

        characters.add(
                new Character("Dara", CharacterType.HEALER, 4)
        );

        characters.add(
                new Character("Merlin", CharacterType.MAGE, 7)
        );

        characters.add(
                new Character("Gorn", CharacterType.WARRIOR, 3)
        );

        characters.add(
                new Character("Luna", CharacterType.HEALER, 5)
        );

        characters.add(
                new Character("Robin", CharacterType.ARCHER, 1)
        );

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(characters);
            window.setVisible(true);
        });
    }
}

import com.example.javafxsnakegame.Block;
import com.example.javafxsnakegame.Field;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BlockTest {
    private Field mockField;
    private static final int FIELD_WIDTH = 30;
    private static final int FIELD_HEIGHT = 15;


    @Test
    void testMoveRightAndWrap() {

        Block block = new Block(FIELD_WIDTH - 1, 7, null, mockField);
        block.direction = Block.RIGHT;
        block.update();

        assertEquals(0, block.posX);
    }
}

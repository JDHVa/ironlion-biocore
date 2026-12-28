package first.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import first.robot.Constants.Mode;
import org.junit.jupiter.api.Test;

class ModeTest {
  @Test
  void realRobotIgnoresDesktopMode() {
    for (Mode desktopMode : Mode.values()) {
      assertEquals(Mode.REAL, Mode.select(true, desktopMode));
    }
  }

  @Test
  void desktopUsesRequestedMode() {
    assertEquals(Mode.SIM, Mode.select(false, Mode.SIM));
    assertEquals(Mode.REPLAY, Mode.select(false, Mode.REPLAY));
  }
}

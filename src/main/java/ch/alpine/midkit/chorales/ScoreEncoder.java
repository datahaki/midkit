// code by jph
package ch.alpine.midkit.chorales;

import java.nio.file.Path;
import java.util.function.Function;

import ch.alpine.extern.RemoveAdjacentDuplicates;
import ch.alpine.sonata.Joint;
import ch.alpine.sonata.KeySignature;
import ch.alpine.sonata.ScoreArray;
import ch.alpine.sonata.enc.ScoreIO;
import ch.alpine.sonata.jnt.ScoreArrays;
import ch.alpine.sonata.jnt.ScoreJoint0;
import ch.alpine.sonata.scr.Score;
import ch.alpine.sonata.utl.Normalization;
import ch.alpine.tensor.Tensor;
import ch.alpine.tensor.Throw;

public enum ScoreEncoder {
  ;
  public static Tensor file(Path file, Function<Joint, Tensor> function) {
    Score score = ScoreIO.read(file);
    Normalization.keySignature0(score);
    Throw.unless(score.keySignature.equals(KeySignature.C));
    int ticks = score.ticks();
    ScoreArray scoreArray = ScoreArrays.create(score.voices, ticks);
    ScoreJoint0 scoreJoint0 = new ScoreJoint0(scoreArray, 0, ticks);
    int size = scoreJoint0.navigableMap.size();
    return Tensor.wrap(RemoveAdjacentDuplicates.of( //
        scoreJoint0.navigableMap.values().stream().map(function), //
        size));
  }
}

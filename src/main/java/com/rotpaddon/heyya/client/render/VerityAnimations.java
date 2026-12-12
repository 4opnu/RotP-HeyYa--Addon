package com.rotpaddon.heyya.client.render;

/** Keyframes imported from the user's verity dance.bbmodel. All channels use linear interpolation. */
final class VerityAnimations {
    static final float TALK_LENGTH = 0.5F;
    static final float DANCE_LENGTH = 7.25F;

    static final class Channel {
        final float[] times;
        final float[][] values;
        Channel(float[] times, float[][] values) {
            this.times = times;
            this.values = values;
        }
        float[] at(float time) {
            if (time <= times[0]) return values[0].clone();
            int last = times.length - 1;
            if (time >= times[last]) return values[last].clone();
            for (int i = 0; i < last; i++) {
                if (time <= times[i + 1]) {
                    float span = times[i + 1] - times[i];
                    float t = span <= 0 ? 0 : (time - times[i]) / span;
                    return new float[] {
                        values[i][0] + (values[i + 1][0] - values[i][0]) * t,
                        values[i][1] + (values[i + 1][1] - values[i][1]) * t,
                        values[i][2] + (values[i + 1][2] - values[i][2]) * t
                    };
                }
            }
            return values[last].clone();
        }
    }

    static final Channel TALK_SCALE = new Channel(
        new float[] {0.0F, 0.25F, 0.5F},
        new float[][] {
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.2F, 1.0F},
        {1.0F, 1.0F, 1.0F}
    });
    static final Channel DANCE_ROTATION = new Channel(
        new float[] {0.0F, 0.5F, 0.75F, 1.0F, 1.5F, 2.0F, 2.25F, 2.5F, 2.75F, 3.5F, 4.0F, 4.25F, 4.75F, 5.25F, 5.5F, 5.75F, 6.0F, 6.75F, 7.25F},
        new float[][] {
        {0.0F, 0.0F, 0.0F},
        {0.0F, 0.0F, 0.0F},
        {0.0F, 0.0F, 0.0F},
        {0.0F, -20.0F, 27.5F},
        {-19.0596F, 16.8896F, -34.2908F},
        {0.0F, 0.0F, 0.0F},
        {0.0F, -97.5F, 0.0F},
        {0.0F, -247.5F, 0.0F},
        {0.0F, -362.5F, 0.0F},
        {-0.1089F, -357.5027F, 177.4977F},
        {0.0F, 0.0F, 0.0F},
        {0.0F, -20.0F, 27.5F},
        {-19.0596F, 16.8896F, -34.2908F},
        {0.0F, 0.0F, 0.0F},
        {0.0F, -97.5F, 0.0F},
        {0.0F, -247.5F, 0.0F},
        {0.0F, -362.5F, 0.0F},
        {-0.1089F, -357.5027F, 177.4977F},
        {0.0F, 0.0F, 0.0F}
    });
    static final Channel DANCE_POSITION = new Channel(
        new float[] {0.0F, 0.5F, 0.75F, 2.0F, 2.75F, 3.5F, 4.0F, 5.25F, 6.0F, 6.75F, 7.25F},
        new float[][] {
        {0.0F, -14.0F, 0.0F},
        {0.0F, -14.0F, 0.0F},
        {0.0F, 3.0F, 0.0F},
        {0.0F, 3.0F, 0.0F},
        {0.0F, 3.0F, 0.0F},
        {0.0F, 36.0F, 0.0F},
        {0.0F, 3.0F, 0.0F},
        {0.0F, 3.0F, 0.0F},
        {0.0F, 3.0F, 0.0F},
        {0.0F, 36.0F, 0.0F},
        {0.0F, 3.0F, 0.0F}
    });
    static final Channel DANCE_SCALE = new Channel(
        new float[] {0.0F, 0.5F, 0.75F, 1.0F, 1.25F, 1.5F, 1.75F, 2.0F, 4.0F, 4.25F, 4.5F, 4.75F, 5.0F, 5.25F, 7.25F},
        new float[][] {
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.3F, 1.0F},
        {1.0F, 1.1F, 1.0F},
        {1.0F, 1.2F, 1.0F},
        {1.0F, 1.1F, 1.0F},
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.3F, 1.0F},
        {1.0F, 1.1F, 1.0F},
        {1.0F, 1.2F, 1.0F},
        {1.0F, 1.1F, 1.0F},
        {1.0F, 1.0F, 1.0F},
        {1.0F, 1.0F, 1.0F}
    });

    private VerityAnimations() {}
}

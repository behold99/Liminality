package net.behold.liminality;

    public record MultiBlockDimensions(int width, int height,int depth) {
        public MultiBlockDimensions {
            if (width < 1 || width > 5 ||
                    height < 1 || height > 5 ||
                    depth < 1 || depth > 5) {
                throw new IllegalArgumentException("Dimensions Must be Between 1 and 5");
            }
        }
    }

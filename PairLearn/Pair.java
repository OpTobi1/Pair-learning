package PairLearn;


import java.util.Objects;

/**
     * A generic class representing a Pair of elements.
     *
     * @param <T> the type of the first element in the Pair
     * @param <U> the type of the second element in the Pair
     */
    public class Pair<T, U> {
        private T first;
        private U second;

        /**
         * Constructs a Pair object with the specified elements.
         *
         * @param first  the first element of the Pair
         * @param second the second element of the Pair
         */
        public Pair(T first, U second) {
            this.first = first;
            this.second = second;
        }

        /**
         * Returns the first element of the Pair.
         *
         * @return the first element
         */
        public T getFirst() {
            return first;
        }

        /**
         * Sets the first element of the Pair.
         *
         * @param first the new value for the first element
         */
        public void setFirst(T first) {
            this.first = first;
        }

        /**
         * Returns the second element of the Pair.
         *
         * @return the second element
         */
        public U getSecond() {
            return second;
        }

        /**
         * Sets the second element of the Pair.
         *
         * @param second the new value for the second element
         */
        public void setSecond(U second) {
            this.second = second;
        }

        /**
         * Returns a String representation of the Pair.
         *
         * @return a String representation of the Pair
         */
        @Override
        public String toString() {
            return "< " + this.first + " , " + this.second + " > ";
        }

        /**
         * Checks if this Pair is equal to another object.
         *
         * @param obj the object to compare with this Pair
         * @return true if the object is equal to this Pair, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if(!(obj instanceof Pair)) return false;
            Pair<?,?> other = (Pair<?, ?>) obj;
            return Objects.equals(other.first , this.first) && Objects.equals(other.second , this.second);
        }

        /**
         * Creates a new Pair with swapped elements.
         *
         * @return a new Pair with swapped elements
         */
        public Pair<U, T> swap() {
            Pair<U,T> pair1 = new Pair<>(this.second,this.first);
            return  pair1;
        }

        /**
         * Checks if either of the elements in the Pair is null.
         *
         * @return true if either element is null, false otherwise
         */
        public boolean hasNullElement() {
            return this.first == null || this.second == null;
        }

        /**
         * Combines the elements of this Pair with the elements of another Pair
         * to create a new Pair.
         *
         * @param third the type of the third element in the resulting Pair
         * @return a new Pair with the combined elements
         */
        public Pair<Pair<T, U>, U> combine(U third) {
            return new Pair<>(this , third);
        }
    }

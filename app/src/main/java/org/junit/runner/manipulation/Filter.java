package org.junit.runner.manipulation;

import java.util.Iterator;
import org.junit.runner.Description;

public abstract class Filter {
    public static final Filter ALL = new Filter() {
        @Override
        public void apply(Object obj) throws NoTestsRemainException {
        }

        @Override
        public String describe() {
            return "all tests";
        }

        @Override
        public Filter intersect(Filter filter) {
            return filter;
        }

        @Override
        public boolean shouldRun(Description description) {
            return true;
        }
    };

    public static Filter matchMethodDescription(final Description description) {
        return new Filter() {
            @Override
            public String describe() {
                return String.format("Method %s", description.getDisplayName());
            }

            @Override
            public boolean shouldRun(Description description2) {
                if (description2.isTest()) {
                    return description.equals(description2);
                }
                Iterator<Description> it = description2.getChildren().iterator();
                while (it.hasNext()) {
                    if (shouldRun(it.next())) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public void apply(Object obj) throws NoTestsRemainException {
        if (obj instanceof Filterable) {
            ((Filterable) obj).filter(this);
        }
    }

    public abstract String describe();

    public Filter intersect(final Filter filter) {
        return (filter == this || filter == ALL) ? this : new Filter() {
            @Override
            public String describe() {
                return this.describe() + " and " + filter.describe();
            }

            @Override
            public boolean shouldRun(Description description) {
                return this.shouldRun(description) && filter.shouldRun(description);
            }
        };
    }

    public abstract boolean shouldRun(Description description);
}

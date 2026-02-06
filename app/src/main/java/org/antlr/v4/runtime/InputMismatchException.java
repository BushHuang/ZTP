package org.antlr.v4.runtime;

public class InputMismatchException extends RecognitionException {
    public InputMismatchException(Parser parser) {
        super(parser, parser.getInputStream(), parser._ctx);
        setOffendingToken(parser.getCurrentToken());
    }
}

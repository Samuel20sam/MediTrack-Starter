package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.function.Function;

/**
 * Reads answers from the console and asks again until the answer is valid, so one typo never throws
 * the user out of a form.
 *
 * <p>Validation is passed in as a function, for example
 * {@code readValid("Age: ", text -> Validator.validateAge(Validator.parseInt(text, "age")))}. If the
 * function throws {@link InvalidDataException}, its message is printed and the question is asked
 * again.</p>
 */
public class ConsoleInput {

    /** Thrown when the input ends (Ctrl+Z / Ctrl+D, or the end of a piped file). */
    public static final class InputClosedException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        /** Creates the exception. */
        public InputClosedException() {
            super("No more input");
        }
    }

    private BufferedReader reader;
    private PrintStream out;
    private boolean echo;

    /**
     * Creates the reader.
     *
     * @param in   where answers come from, usually {@code System.in}
     * @param out  where questions are printed
     * @param echo true to print every answer after its question, which makes a transcript readable
     *             when the input comes from a file
     */
    public ConsoleInput(InputStream in, PrintStream out, boolean echo) {
        // TODO: implement this constructor
    }

    /**
     * Prints the prompt and reads one line.
     *
     * @param prompt the question
     * @return the answer, trimmed
     */
    public String readLine(String prompt) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readLine");
    }

    /**
     * Asks until the parser accepts the answer.
     *
     * @param prompt the question
     * @param parser turns the answer into a value, or throws {@link InvalidDataException}
     * @param <T>    the value type
     * @return the value
     */
    public <T> T readValid(String prompt, Function<String, T> parser) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readValid");
    }

    /**
     * Like {@link #readValid}, but an empty answer means "skip" and returns {@code null}.
     *
     * @param prompt the question
     * @param parser turns a non-empty answer into a value, or throws {@link InvalidDataException}
     * @param <T>    the value type
     * @return the value, or {@code null} if the answer was empty
     */
    public <T> T readOptional(String prompt, Function<String, T> parser) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readOptional");
    }

    /**
     * Asks for non-empty text.
     *
     * @param prompt the question
     * @return the answer
     */
    public String readRequired(String prompt) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readRequired");
    }

    /**
     * Asks for a whole number between {@code min} and {@code max}.
     *
     * @param prompt the question
     * @param min    the smallest allowed
     * @param max    the largest allowed
     * @return the number
     */
    public int readInt(String prompt, int min, int max) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readInt");
    }

    /**
     * Asks for an entity ID. "P1001", "p1001" and "1001" are all accepted.
     *
     * @param prompt the question
     * @return the numeric ID
     */
    public int readId(String prompt) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readId");
    }

    /**
     * Parses an ID with or without its letter prefix.
     *
     * @param text for example "P1001" or "1001"
     * @return the numeric ID
     */
    public static int parseId(String text) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.parseId");
    }

    /**
     * Asks a yes/no question.
     *
     * @param prompt the question
     * @return true for y/yes, false for n/no
     */
    public boolean readYesNo(String prompt) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readYesNo");
    }

    /**
     * Parses a yes/no answer.
     *
     * @param text y, yes, n or no, in any case
     * @return true for yes, false for no
     */
    public static boolean parseYesNo(String text) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.parseYesNo");
    }

    /**
     * Asks for a date, or returns {@code defaultDate} on an empty answer.
     *
     * @param prompt      the question
     * @param defaultDate used when the answer is empty
     * @return the date
     */
    public LocalDate readDate(String prompt, LocalDate defaultDate) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readDate");
    }

    /**
     * Asks for a date and time in {@code yyyy-MM-dd HH:mm} format.
     *
     * @param prompt the question
     * @return the date and time
     */
    public LocalDateTime readDateTime(String prompt) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readDateTime");
    }

    /**
     * Prints a numbered list of enum constants and asks for one. A generic method for any enum.
     *
     * @param title   the heading
     * @param options the constants, usually {@code SomeEnum.values()}
     * @param label   how to show each constant
     * @param <E>     the enum type
     * @return the chosen constant
     */
    public <E extends Enum<E>> E readChoice(String title, E[] options, Function<E, String> label) {
        // TODO: implement
        throw new UnsupportedOperationException("TODO: ConsoleInput.readChoice");
    }
}

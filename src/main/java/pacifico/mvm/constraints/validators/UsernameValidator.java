package pacifico.mvm.constraints.validators;
import java.util.HashSet;
import java.util.Set;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import pacifico.mvm.constraints.Username;

/**
* @author Matheus Pacifico
*/
public class UsernameValidator implements ConstraintValidator<Username, CharSequence> {
	
	// Violation messages
	private static final String CHAR_NOT_ALLOWED = "username can only use lowercase letters, numbers, underscores and periods";
	private static final String TOO_LONG = "username can be a maximum of 30 characters";
	private static final String CONSECUTIVE_PERIODS = "username cannot have more than one period in a row";
	private static final String START_WITH_PERIOD = "username cannot start with a period";
	private static final String END_WITH_PERIOD = "username cannot end with a period";
	
	private static final Set<String> RESERVED_WORDS;
	
	private boolean checkReservedWord;

	@Override
	public void initialize(Username annotation) {
		this.checkReservedWord = annotation.checkReservedWord();
	}
    
	@Override
	public boolean isValid(CharSequence value, ConstraintValidatorContext context) {
		if (value == null) {
            return true;
        }
		if (value.length() > 30) {
			buildConstraintViolationWithTemplate(context, TOO_LONG);
			return false;
		}
		if (containsNotAllowedCharacter(value, context)) {
			return false; 
		}
		return !(checkReservedWord && isReservedWord(value));
	}

	public static boolean containsNotAllowedCharacter(CharSequence str, ConstraintValidatorContext context) {
		if (theFirstCharacterIsADotOrNotAllowed(str.charAt(0), context)) {
			return true; 
		}
		boolean thisCharIsPrecededByDot = false;
		int strLength = str.length();
		for (int i = 1; i < strLength; i++) {
			int ch = str.charAt(i);
			if (isAllowedAndNotADot(ch)) {
				thisCharIsPrecededByDot = false;
			} else if (ch == '.') {
				if (thisCharIsPrecededByDot) {
					buildConstraintViolationWithTemplate(context, CONSECUTIVE_PERIODS);
					return true; 
				}
				thisCharIsPrecededByDot = true;
			} else {
				buildConstraintViolationWithTemplate(context, CHAR_NOT_ALLOWED);
				return true;
			}
		}
		if (thisCharIsPrecededByDot) {
			buildConstraintViolationWithTemplate(context, END_WITH_PERIOD);
		}
		return thisCharIsPrecededByDot;
	}
	
	private static boolean theFirstCharacterIsADotOrNotAllowed(int ch, ConstraintValidatorContext context) {
		if (ch == '.') {
			buildConstraintViolationWithTemplate(context, START_WITH_PERIOD);
			return true;
		} else if(!isAllowedAndNotADot(ch)) {
			buildConstraintViolationWithTemplate(context, CHAR_NOT_ALLOWED);
			return true;
		}
		return false;
	}
	
	private static void buildConstraintViolationWithTemplate(ConstraintValidatorContext context, String message) {
		context.buildConstraintViolationWithTemplate(message)
		.addConstraintViolation()
		.disableDefaultConstraintViolation();
	}
	
	private static boolean isAllowedAndNotADot(int ch) {
		return ((ch >= 'a' && ch <= 'z') || (ch == '_') 
				|| (ch >= '0' && ch <= '9')); 
	}
	
	public static boolean isAllowed(int ch) {
		return ((ch >= 'a' && ch <= 'z') || (ch == '_') 
				|| (ch >= '0' && ch <= '9') || (ch == '.')); 
	}
	
	public static boolean isReservedWord(CharSequence value) {
		return RESERVED_WORDS.contains(value.toString());
	}
	
	static {
		RESERVED_WORDS = new HashSet<>(Set.of(
			"about",
			"account",
			"accounts",
			"activate",
			"activity",
			"ad",
			"adm",
			"admin",
			"advertising",
			"analysis",
			"analytics",
			"anon",
			"anonymous",
			"api",
			"app",
			"apps",
			"archive",
			"archives",
			"article",
			"auth",
			"authentication",
			"backup",
			"banner",
			"banners",
			"bin",
			"collection",
			"collections",
			"comment",
			"comments",
			"credential",
			"credentials",
			"dislike",
			"dislikes",
			"explore",
			"facebook",
			"follow",
			"followed",
			"followeds",
			"follower",
			"followers",
			"following",
			"follows",
			"hashtag",
			"hashtags",
			"help",
			"home",
			"instagram",
			"like",
			"likes",
			"list",
			"lists",
			"login",
			"new",
			"notification",
			"notifications",
			"oauth",
			"oauth2",
			"openid",
			"p",
			"password",
			"passwords",
			"place",
			"places",
			"post",
			"posts",
			"privacy",
			"profile",
			"profiles",
			"rate",
			"rates",
			"rating",
			"react",
			"reacts",
			"reaction",
			"reactions",
			"review",
			"reviews",
			"root",
			"save",
			"saved",
			"saves",
			"search",
			"sign",
			"signup",
			"support",
			"tag",
			"tags",
			"threads",
			"trailblaze",
			"twitter",
			"user",
			"users",
			"x",
			"your_activity")
		);
	}

}

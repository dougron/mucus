package main.java.com.dougron.mucus.algorithms.random_melody_generator;

public enum Parameter
{
	PHRASE_LENGTH, TIME_SIGNATURE, PHRASE_START_PERCENT, PHRASE_END_PERCENT, 
	STRUCTURE_TONE_SPACING, TEMPO, XMLKEY, START_NOTE, 
	STRUCTURE_TONE_GENERATOR,
	STRUCTURE_TONE_CONTOUR, STRUCTURE_TONE_VECTOR, 		// these have been kept in place for the RandomMelodyGenerator. Should not be used in generator_poopline
	STRUCTURE_TONE_MULTIPLIER, CHORD_LIST_GENERATOR, EMBELLISHMENT_CLEARANCE, EMBELLISHMENT_REPETITION_PATTERN, MUG_LISTS,
//	MUG_COUNT_0, MUG_COUNT_1, MUG_COUNT_2, MUG_COUNT_3,
//	MUG_PITCH_0, MUG_PITCH_1, MUG_PITCH_2, MUG_PITCH_3,
//	MUG_RHYTHM_0, MUG_RHYTHM_1, MUG_RHYTHM_2, MUG_RHYTHM_3, 
	MUG_LIST_COUNT, MUG_LIST_RHYTHM, MUG_LIST_PITCH, 
	USE_STRUCTURE_TONE_SYNCOPATOR, STRUCTURE_TONE_SYNCOPATION, 
	USE_STRUCTURE_TONE_HARMONIZER, STRUCTURE_TONE_HARMONIZER,
	TESSITURA_START_NOTE, TESSITURA_MELODY_RANGE, TESSITURA_SOLVER, 
	PATTERN_EMBELLISHER, 	// a depreciated Parameter kept for backwards compatibility. Use EMBELLISHMENT_GENERATOR for all embellishment activities 
	EMBELLISHMENT_GENERATOR,
	LOOP_MODEL,	// for whether a phrase will loop in playback or be continuous with other phrases on one or both sides
	DURATION, PLUGIN_RUNNER, DURATION_EMBELLISHMENT, DURATION_STRUCTURE_TONE,
	CHORD_ANALYZER,		// which ChordSequenceKeyAnalyzer works out the key and function of each chord
	DYNAMIC,			// the overall dynamic (pp to ff) that note velocities are scaled from
	POST_EMBELLISHMENT_GENERATOR,	// embellishments after a structure tone (before the next structure tone's embellishments)
	DURATION_POST_EMBELLISHMENT,	// the durations of the embellishments after structure tones
	PASSING_STRUCTURE_TONE_GENERATOR	// structure tones that are not chord tones, passing between chord-tone ones
}

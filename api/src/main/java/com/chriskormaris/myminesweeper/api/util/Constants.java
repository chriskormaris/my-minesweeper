package com.chriskormaris.myminesweeper.api.util;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class Constants {

	public static final int DEFAULT_NUM_OF_ROWS = 10;
	public static final int DEFAULT_NUM_OF_COLUMNS = 10;

	public static final int DEFAULT_NUM_OF_MINES = 10;

	public static final int DEFAULT_GAME_OVER_SECONDS = 100;

	public static final long AI_MOVE_MILLISECONDS = 200;

}

package com.mayank.sudokuvalidator.model;

public class SudokuGrid {
	private int[][] grid;

	public SudokuGrid() {
	}

	public SudokuGrid(int[][] grid) {
		setGrid(grid);
	}

	public int[][] getGrid() {
		return grid;
	}

	public void setGrid(int[][] grid) {
		if (grid == null) {
			System.out.println("Grid cannot be null");
		}
		if (grid.length != 9) {
			System.out.println("Grid must have 9 rows");
		}
		for (int i = 0; i < 9; i++) {
			if (grid[i].length != 9) {
				System.out.println("Each row must have 9 columns");
			}
			for (int j = 0; j < 9; j++) {
				if (grid[i][j] < 1 || grid[i][j] > 9) {
					System.out.println("Invalid number at position (" + i + "," + j + ")");
				}
			}
		}
		this.grid = grid;
	}
}

def print_board(board):
    print("\n")
    for i in range(3):
        print(f" {board[i*3]} | {board[i*3 + 1]} | {board[i*3 + 2]} ")
        if i < 2:
            print("---|---|---")
    print("\n")

def check_winner(board, player):
    win_conditions = [
        [0, 1, 2], [3, 4, 5], [6, 7, 8],  # Rows
        [0, 3, 6], [1, 4, 7], [2, 5, 8],  # Columns
        [0, 4, 8], [2, 4, 6]              # Diagonals
    ]
    return any(all(board[pos] == player for pos in condition) for condition in win_conditions)

def play_game():
    board = [str(i) for i in range(1, 10)]
    current_player = "X"
    moves = 0

    print("Welcome to Tic-Tac-Toe! Choose a position (1-9) to make your move.")

    while moves < 9:
        print_board(board)
        try:
            choice = int(input(f"Player {current_player}, enter your move (1-9): ")) - 1
            if choice < 0 or choice > 8 or board[choice] in ["X", "O"]:
                print("Invalid move. That spot is either taken or out of range. Try again.")
                continue
        except ValueError:
            print("Please enter a valid number between 1 and 9.")
            continue

        board[choice] = current_player
        moves += 1

        if check_winner(board, current_player):
            print_board(board)
            print(f"Player {current_player} wins!")
            return

        current_player = "O" if current_player == "X" else "X"

    print_board(board)
    print("It's a tie!")

if __name__ == "__main__":
    play_game()

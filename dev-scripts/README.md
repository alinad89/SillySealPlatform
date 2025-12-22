## Complete Workflow

To set up a fully populated test environment:

```bash
# 1. One-time setup: Install dependencies
cd dev-scripts
./setup_venv.sh

# 2. Make sure Keycloak and the API are running

# 3. Create admin and developer users in Keycloak (see Setup section)

# 4. Run all scripts at once
./run_populate_all.sh

# Now you have a fully populated platform!
```

**Or run individually:**
```bash
cd dev-scripts
./run_populate_games.sh    # Creates games
./run_approve_games.sh     # Approves games
./run_populate_users.sh    # Creates users & friends
```

## Clean Up

To remove all data:
- **Games**: Delete through admin interface or reset database
- **Users**: Delete from Keycloak admin console or reset database
- **Database reset**: Change `spring.jpa.hibernate.ddl-auto` to `create` in `application.properties` and restart

---

Happy Testing! 🎮



# Development Scripts

Scripts for populating the Silly Seal Platform with dummy data for testing and development.

## Directory Structure

```
dev-scripts/
├── data-population/         # Python scripts for data generation
│   ├── populate_dummy_games.py
│   ├── populate_dummy_users.py
│   ├── approve_games.py
│   ├── create_dev_admin_users.py
│   └── requirements.txt
├── run-populate-games.sh    # Shell wrapper scripts
├── run-approve-games.sh
├── run-populate-users.sh
├── run-populate-all.sh
├── populate-all.sh
├── setup-venv.sh
├── test-auth.sh
└── README.md (this file)
```

## Prerequisites

1. **Python 3.7+** installed
2. **Keycloak** running on `http://localhost:8180`
3. **Platform API** running on `http://localhost:8082`
4. Required Keycloak users (see below)

## Setup

### 1. Install Python Dependencies

**Modern Linux (Ubuntu 23.04+, Debian 12+) - Recommended:**

```bash
# One-time setup: Create virtual environment and install dependencies
cd dev-scripts
./setup_venv.sh
```

This creates a Python virtual environment at the project root and installs all dependencies safely without affecting your system Python.

**Alternative (if you prefer manual setup):**

```bash
# Create virtual environment at project root
python3 -m venv venv

# Activate it
source venv/bin/activate

# Install dependencies
pip install -r dev-scripts/data-population/requirements.txt

# When done, deactivate
deactivate
```

**Note:** If you get "python3-venv is not installed", run:
```bash
sudo apt install python3-venv python3-full
```

### 2. Create Keycloak Users

You need to create two users in Keycloak:

#### Developer User
- **Username**: `developer`
- **Password**: `developer`
- **Roles**: `developer`

#### Admin User
- **Username**: `admin`
- **Password**: `admin`
- **Roles**: `admin`

**How to create users in Keycloak:**
1. Go to `http://localhost:8180`
2. Login to admin console
3. Select `sillyseal` realm
4. Go to Users → Add User
5. Set username and email
6. Go to Credentials tab → Set Password (disable temporary)
7. Go to Role Mapping tab → Assign Roles

## Usage

**Easy Method (Recommended):** Use the wrapper scripts that handle the virtual environment automatically:

```bash
cd dev-scripts
./run_populate_games.sh    # Step 1: Create games
./run_approve_games.sh     # Step 2: Approve games
./run_populate_users.sh    # Step 3: Create users

# Or run everything at once:
./run_populate_all.sh
```

**Manual Method:** If you prefer to run Python directly:

```bash
source venv/bin/activate
python3 dev-scripts/data-population/populate_dummy_games.py
python3 dev-scripts/data-population/approve_games.py
python3 dev-scripts/data-population/populate_dummy_users.py
deactivate
```

---

### Step 1: Populate Dummy Games

Run the game population script as a developer:

```bash
cd dev-scripts
./run_populate_games.sh
```

Or manually:
```bash
source venv/bin/activate
python3 dev-scripts/data-population/populate_dummy_games.py
deactivate
```

This will:
- Authenticate as the developer user
- Register the developer on the platform
- Create 10 different dummy games with:
  - Auto-generated thumbnail images
  - Auto-generated cover images
  - Game metadata (name, description, rules, tags)
  - External game URLs
- Mark all games as "ready for publishing"

**Games created:**
1. Chess Master
2. Tic Tac Toe Arena
3. Connect Four Champions
4. Sudoku Solver Pro
5. Memory Match Mania
6. Checkers Royale
7. 2048 Deluxe
8. Minesweeper Extreme
9. Reversi Master
10. Solitaire Kingdom

### Step 2: Approve Games (Admin)

After creating the games, they need admin approval:

```bash
cd dev-scripts
./run_approve_games.sh
```

Or manually:
```bash
source venv/bin/activate
python3 dev-scripts/data-population/approve_games.py
deactivate
```

This will:
- Authenticate as the admin user
- Fetch all games from the platform
- Mark them all as "ONLINE" (approved)

Now the games are available on the platform!

### Step 3: Create Dummy Users & Friends

Create player accounts and establish friend connections:

```bash
cd dev-scripts
./run_populate_users.sh
```

Or manually:
```bash
source venv/bin/activate
python3 dev-scripts/data-population/populate_dummy_users.py
deactivate
```

This will:
- Create 10 player accounts in Keycloak with the `player` role
- Register them all on the platform
- Create a network of friend requests between users
- Auto-accept ~60% of friend requests (leaving some pending)

**Users created:**
1. alice_wonder (Alice Wonder)
2. bob_builder (Bob Builder)
3. charlie_brown (Charlie Brown)
4. diana_prince (Diana Prince)
5. ethan_hunt (Ethan Hunt)
6. fiona_apple (Fiona Apple)
7. george_lucas (George Lucas)
8. hannah_montana (Hannah Montana)
9. ivan_terrible (Ivan Terrible)
10. jane_doe (Jane Doe)

All users have password: **`player123`**

You can log in as any of these users to test:
- Friend lists
- Friend requests (pending and accepted)
- Social features
- Multiplayer lobbies

## Customization

### Using Different Credentials

If you want to use different usernames/passwords, modify the function calls in the scripts:

**For populate_dummy_games.py:**
```python
token = get_developer_token(username="your_username", password="your_password")
```

**For approve_games.py:**
```python
token = get_admin_token(username="your_username", password="your_password")
```

### Adding More Games

Edit the `DUMMY_GAMES` list in `dev-scripts/data-population/populate_dummy_games.py`:

```python
{
    "name": "Your Game Name",
    "key": "your-game-key",
    "description": "Full description...",
    "shortDescription": "Short description",
    "rules": "Game rules...",
    "tags": ["tag1", "tag2"],
    "version": "1.0.0",
    "url": "https://your-game-url.com",
    "color": "#HEXCOLOR"  # For generated images
}
```

## Troubleshooting

### Authentication Failed

- Ensure Keycloak is running: `http://localhost:8180`
- Verify the client secret in `.env` matches the script
- Check that users exist with correct roles

### Connection Refused

- Make sure the Spring Boot application is running on port `8082`
- Check `application.properties` for the correct port

### Games Not Creating

- Check the API logs for errors
- Verify the developer is properly registered
- Ensure multipart file upload is enabled (should be by default)

### Images Not Generating

If you get font errors, the script will fallback to default fonts. To use better fonts:

```bash
# Ubuntu/Debian
sudo apt-get install fonts-dejavu

# macOS (usually pre-installed)
# No action needed

# Windows
# DejaVu fonts should be in C:\Windows\Fonts
```

### Adding More Users

Edit the `DUMMY_USERS` list in `dev-scripts/data-population/populate_dummy_users.py`:

```python
{
    "username": "new_user",
    "email": "new@example.com",
    "firstName": "First",
    "lastName": "Last",
    "password": "player123"
}
```

### Customizing Friend Connections

Edit the `FRIEND_CONNECTIONS` list to define who sends friend requests to whom:

```python
FRIEND_CONNECTIONS = [
    ("user1", "user2"),  # user1 sends request to user2
    ("user2", "user3"),
    # Add more connections...
]
```

## API Endpoints Used

### Game Scripts
- `POST /api/developers` - Register developer
- `POST /api/games` - Create game
- `PATCH /api/games/{id}/status` - Change game status
- `GET /api/games` - List all games

### User Scripts
- `POST /api/players` - Register player
- `POST /api/friend-requests` - Send friend request
- `GET /api/friend-requests/me` - Get friend requests
- `PATCH /api/friend-requests/{id}/accepted` - Accept friend request
- `GET /api/friend-lists/me` - Get friend list

## Notes

### Games
- Images are generated dynamically with the game name and a color
- All games use external URLs (no backend files uploaded)
- Games are created with various tags for filtering
- The approval script approves ALL games in the system

### Users & Social
- All player accounts have the same password: `player123`
- Users are created with realistic names for testing
- Friend requests are randomly auto-accepted (~60%)
- Some friend requests remain pending for testing the request flow
- The script uses Keycloak Admin API to create users programmatically


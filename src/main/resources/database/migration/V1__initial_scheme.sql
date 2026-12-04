CREATE TYPE violation_type as ENUM(
	'FRAUD',
    'OFFENCE'
);

CREATE TYPE message_policy_enum as ENUM(
	'NO_ONE',
    'ONLY_FRIENDS',
    'EVERYBODY'
);

CREATE TYPE chat_user_role as ENUM(
	'USER',
	'ADMIN'
);

CREATE TYPE source_type as ENUM(
	'CHAT',
	'USER',
    'ACTIVITY_REQUEST'
);

CREATE TABLE request_participants(
	user_id					UUID				NOT NULL,
	activity_request_id		UUID				NOT NULL,
	PRIMARY KEY				(user_id, activity_request_id)	
);
CREATE INDEX idx_rp_activity_request ON request_participants(activity_request_id);

CREATE TABLE profile(
	user_id					UUID				PRIMARY KEY,
	message_policy			message_policy_enum NOT NULL DEFAULT 'EVERYBODY'
);

CREATE TABLE friends(
	user_id					UUID				NOT NULL,
	friend_id				UUID				NOT NULL,
	PRIMARY KEY				(user_id, friend_id),
	CONSTRAINT chk_friends_no_self_or_repeat CHECK (user_id < friend_id)
);
CREATE INDEX idx_friends_friend ON friends(friend_id);

CREATE TABLE message(
	id						UUID				PRIMARY KEY,
	sender_id				UUID				NOT NULL,
	source_id				UUID				NOT NULL,
	source					source_type			NOT NULL,
	message					VARCHAR(512)		NOT NULL CHECK (btrim(message) <> ''),
	created_at				TIMESTAMPTZ			NOT NULL DEFAULT now()
);
CREATE INDEX idx_message_source ON message(source, source_id, created_at);

CREATE TABLE report(
	id						UUID				PRIMARY KEY,
	reporter_id				UUID				NOT NULL,
	responder_id			UUID				NOT NULL,
	activity_request_id		UUID				NOT NULL,
	message_id				UUID				NOT NULL REFERENCES message(id),
	violation				violation_type		NOT NULL,
	description				VARCHAR(512)		NOT NULL CHECK (btrim(description) <> ''),
	created_at				TIMESTAMPTZ			NOT NULL DEFAULT now(),
	closed_by				UUID				DEFAULT NULL
);
CREATE INDEX idx_report_reporter ON report(reporter_id);
CREATE INDEX idx_report_responder_id ON report(responder_id);
CREATE INDEX idx_report_message ON report(message_id);

CREATE TABLE chat(
	id 						UUID				PRIMARY KEY,
	name					VARCHAR(32)			NOT NULL CHECK (btrim(name) <> ''),
	created_at				TIMESTAMPTZ			NOT NULL DEFAULT now()
);

CREATE TABLE chat_user(
	user_id					UUID				NOT NULL,
	chat_id					UUID				NOT NULL REFERENCES chat(id),
	role					chat_user_role		NOT NULL DEFAULT 'USER',
	PRIMARY KEY				(user_id, chat_id)
);
CREATE INDEX idx_chat_user_chat ON chat_user(chat_id);
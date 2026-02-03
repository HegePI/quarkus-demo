INSERT INTO Todo (id, title, description, assignee, completed)
VALUES (
        1,
        'Buy groceries',
        'Milk, Bread, Eggs, Butter',
        'Alice',
        false
    );
INSERT INTO Todo (id, title, description, assignee, completed)
VALUES (
        2,
        'Walk the dog',
        'Walk the dog before evening',
        'John',
        false
    );
INSERT INTO Todo (id, title, description, assignee, completed)
VALUES (
        3,
        'Do laundry',
        'Do laundry after school',
        'Bob',
        false
    );
INSERT INTO Todo (id, title, description, assignee, completed)
VALUES (
        4,
        'Bag for the trip',
        'Bag essentials for the trip before 1900 hrs',
        'Chris',
        false
    );
ALTER SEQUENCE IF EXISTS todo_seq RESTART WITH 5;
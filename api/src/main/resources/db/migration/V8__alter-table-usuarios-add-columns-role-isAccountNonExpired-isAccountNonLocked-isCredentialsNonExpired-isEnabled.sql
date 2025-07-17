ALTER TABLE usuarios
add column role varchar(50),
add column is_Account_Non_Expired boolean,
add column is_Account_Non_Locked boolean,
add column is_Credentials_Non_Expired boolean,
add column is_Enabled boolean;
Create sequence company_idcompany_seq increment by 1 star 1;
Create sequence company_version_company_seq increment by 1 star 1;
Create sequence version_idversion_seq increment by 1 star 1;
Create sequence aplication_idapp_seq increment by 1 star 1;


CREATE TABLE company (
  Id_company integer DEFAULT nextval(‘company_idcompany_seq’::regclass) not null,
   codigo_company VARCHAR null,
   name_company VARCHAR null,
   description_company VARCHAR null
);


CREATE TABLE version_company (
  version_company_id integer DEFAULT nextval(‘company_version_company_seq’::regclass) not null,
    company_id integer not null,
   version_id integer not null,
   description_company VARCHAR null
);

CREATE TABLE version (
  version_id integer DEFAULT nextval(‘version_idversion_seq’::regclass) not null,
    app_id integer not null,
    version varchar  null,
    version_description VARCHAR null
);


CREATE TABLE application (
  app_id integer DEFAULT nextval(‘aplication_idapp_seq’::regclass) not null,
    app_code varchar null,
    app_name varchar  null,
    app_description VARCHAR null
);


alter table version add constraint fk_version_aplication
foreign key (app_id) references application(app_id)
on update no action on delete no action;
commit;


alter table version_company add constraint fk_version_version_company
foreign key (company_id) references company(id_company)
on update no action on delete no action;
commit;

alter table version_company add constraint fk_version_version
foreign key (version_id) references version(version_id)
on update no action on delete no action;
commit;

create table if not exists es_build_font_metric_indicators(
file_extension varchar(255) not null,
first_bundle varchar(255) null,
build_script varchar(255) null,
node_build varchar(255) null,
browser_build varchar(255) null,
simultaneous_platforms varchar(255) null,
down_stream_name varchar(255) null,
counts Integer null,
tracking_id varchar(255) null,
service_version varchar(255) null,
entity_state varchar(255) null,
constraint es_build_font_metric_indicators_pk primary key(file_extension));
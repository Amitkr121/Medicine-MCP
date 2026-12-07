INSERT INTO medicines (name, generic_name, category, manufacturer, price, stock, description, side_effects, prescription_required) VALUES
-- Paracetamol brands
('Crocin 650', 'Paracetamol', 'Analgesic', 'GSK', 32.50, 150, 'Fever and mild to moderate pain relief.', 'Nausea, skin rash (rare)', FALSE),
('Dolo 650', 'Paracetamol', 'Analgesic', 'Micro Labs', 28.00, 200, 'Fever and mild to moderate pain relief.', 'Nausea, skin rash (rare)', FALSE),
('Panadol 500', 'Paracetamol', 'Analgesic', 'Kenvue', 25.00, 180, 'Fever and mild to moderate pain relief.', 'Nausea, skin rash (rare)', FALSE),

-- Ibuprofen brands
('Brufen 400', 'Ibuprofen', 'NSAID', 'Abbott', 45.00, 90, 'Inflammation, pain, and fever.', 'GI upset, dizziness', FALSE),
('Combiflam 400', 'Ibuprofen', 'NSAID', 'Sanofi', 52.00, 120, 'Pain and inflammation with added caffeine for faster relief.', 'GI upset, dizziness', FALSE),

-- Isosorbide Mononitrate
('Isosorb 20', 'Isosorbide Mononitrate', 'Cardiac', 'IPCA', 95.00, 60, 'Angina pectoris prevention.', 'Headache, hypotension', TRUE),
('Ismo 20', 'Isosorbide Mononitrate', 'Cardiac', 'IPCA', 85.00, 75, 'Angina pectoris prevention.', 'Headache, hypotension', TRUE),
('Isordil 20', 'Isosorbide Mononitrate', 'Cardiac', 'Viatris', 88.00, 45, 'Angina pectoris prevention.', 'Headache, hypotension', TRUE),

-- Amoxicillin
('Mox 500', 'Amoxicillin', 'Antibiotic', 'Alkemist', 62.00, 100, 'Bacterial infections (respiratory, urinary, dental).', 'Diarrhea, rash', TRUE),
('Amoxil 500', 'Amoxicillin', 'Antibiotic', 'GSK', 70.00, 80, 'Bacterial infections (respiratory, urinary, dental).', 'Diarrhea, rash', TRUE),

-- Omeprazole
('Omez 20', 'Omeprazole', 'Antacid', 'Dr. Reddys', 110.00, 130, 'GERD, acid reflux, gastric ulcer.', 'Headache, constipation', FALSE),
('Pantop 40', 'Pantoprazole', 'Antacid', 'Alkemist', 98.00, 110, 'GERD, acid reflux, gastric ulcer.', 'Headache, constipation', FALSE),

-- Atorvastatin
('Atorva 10', 'Atorvastatin', 'Statin', 'Sun Pharma', 75.00, 95, 'Cholesterol management and cardiovascular risk reduction.', 'Muscle pain, liver enzyme elevation', TRUE),
('Lipiget 10', 'Atorvastatin', 'Statin', 'Glenmark', 68.00, 85, 'Cholesterol management and cardiovascular risk reduction.', 'Muscle pain, liver enzyme elevation', TRUE),

-- Cetirizine
('Cetzine 10', 'Cetirizine', 'Antihistamine', 'Alkemist', 30.00, 200, 'Allergic rhinitis, urticaria, hay fever.', 'Drowsiness, dry mouth', FALSE),
('Zyrtec 10', 'Cetirizine', 'Antihistamine', 'UCB', 42.00, 150, 'Allergic rhinitis, urticaria, hay fever.', 'Drowsiness, dry mouth', FALSE),

-- Amlodipine
('Amlong 5', 'Amlodipine', 'Antihypertensive', 'Sun Pharma', 55.00, 110, 'Hypertension and angina.', 'Swelling, dizziness', TRUE),
('Norvasc 5', 'Amlodipine', 'Antihypertensive', 'Pfizer', 78.00, 70, 'Hypertension and angina.', 'Swelling, dizziness', TRUE);
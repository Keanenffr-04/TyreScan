# TyreScan - Official Product Strategy

## 1. Product Vision

TyreScan is an AI-assisted tyre inspection and management platform designed to make tyre inspections more accessible, consistent and informative.

The long-term vision is to serve both individual vehicle owners and professional automotive businesses through one application.

TyreScan must prioritise accuracy, safety, usability and trust.

## 2. Target Markets

TyreScan will serve two markets:

### Consumer Mode
Designed for individual vehicle owners.

Planned capabilities:
- Personal vehicle garage.
- Tyre identification and tyre information.
- Tyre condition records.
- Tread-depth records.
- Visual damage observations.
- Inspection history.
- Maintenance reminders.

### Professional Mode
Designed for:
- Independent tyre shops.
- Automotive workshops.
- Larger inspection businesses.
- Fleet operators.

Planned capabilities:
- Customer and vehicle management.
- Structured tyre inspections.
- Individual tyre records.
- Inspector profiles.
- Inspection history.
- Professional reports.
- Fleet management.
- Business dashboards.

### Initial Launch Market

South Africa is TyreScan's initial launch market. Regulatory requirements, vehicle classes and applicable tyre standards must be researched and verified before they are used in product decisions. International expansion is a later consideration.

South African regulatory research is tracked in the backlog as B-029, B-030 and B-031, and is part of Phase 1 of the roadmap. These are research tasks. No regulatory findings, legal requirements or minimum tread-depth values have been confirmed, and none should be assumed.

## 3. Product Structure

TyreScan will be ONE application with two modes:

1. Consumer Mode.
2. Professional Mode.

Both modes will share underlying inspection technology and common services where appropriate.

Their interfaces, permissions and workflows will be tailored to their respective users.

## 4. Platform Strategy

Android is the initial development platform. iPhone expansion is a long-term product direction, to be evaluated after the Android platform has been established. No iPhone development has been authorised or scheduled.

- Android development and testing will establish the initial foundation.

## 5. Design Direction

The official visual direction is a modern, dark automotive dashboard.

Design principles:
- Dark charcoal backgrounds.
- Clean white typography.
- Orange accent colour for important actions.
- Clear green, amber and red condition indicators.
- Modern cards and structured layouts.
- Simple navigation.
- Professional automotive appearance.

Professional Mode should feel like modern workshop software.

Consumer Mode should feel like a polished automotive ownership app.

The two modes should look related while providing different experiences.

## 6. Core Product Systems

The long-term product may include:

1. Tyre identification and sidewall OCR.
2. Tread-depth measurement and analysis.
3. Visual damage and wear observations.
4. Vehicle and tyre management.
5. Inspection workflows and history.
6. Professional inspection reports.
7. Customer, business and fleet management.
8. Consumer vehicle management.
9. Maintenance reminders.
10. AI-assisted inspection insights.

## 7. Measurement and Safety Principles

Safety and measurement accuracy are essential.

The following rules are mandatory:

- Never claim that an ordinary 2D photograph provides a validated physical tread-depth measurement.
- User-entered readings, such as manual gauge readings, must be distinguishable from experimental estimates.
- Experimental measurement methods must be validated against a professional tread-depth gauge.
- Record uncertainty and confidence where appropriate.
- Never allow AI to independently certify a tyre as safe or roadworthy.
- Visual observations must not be presented as a substitute for a qualified physical inspection.
- Clearly distinguish the four measurement categories: user-entered readings, validated measurements, experimental estimates and unavailable values.
- A user-entered reading is not automatically a validated measurement.

Phone-only tread-depth measurement is a research objective, not an established capability.

## 8. Initial MVP Scope

The intended MVP combines Phase 2 (Android Application Foundation) and Phase 3 (Core Inspection MVP) of the roadmap. This describes intended product scope only. It does not authorise implementation of individual features.

The first Android MVP should focus on:

- Android application foundation.
- Consumer and Professional modes.
- Vehicle profiles.
- Four tyre positions per vehicle.
- Camera integration.
- Sidewall information capture and OCR.
- Manual tread-depth entry.
- Visual damage observations.
- Inspection records.
- Inspection history.

Advanced AI diagnosis, validated phone-only tread measurement, fleet management, subscriptions and iPhone support are outside the initial MVP.

## 9. Technical Direction

Proposed technologies for investigation:

- Kotlin.
- Jetpack Compose.
- Android CameraX.
- Google ML Kit.
- OpenCV.
- ARCore, where supported.
- Room database.
- Firebase or Supabase, pending a documented decision.
- PDF generation for inspection reports.

These are proposed technologies, not final implementation commitments. Technical feasibility must be investigated before approval.

## 10. Development Principles

- Build in small, controlled versions.
- Maximum two small changes or features per version.
- Put additional ideas in BACKLOG.md.
- Update documentation when project decisions or functionality change.
- Test every implemented change.
- Do not introduce unnecessary complexity.
- Explain technical decisions in beginner-friendly language.
- Ask for approval before expanding the approved scope.

## 11. Project Separation

TyreScan is the main application project.

TyreScan TreadLab is a separate research and testing project.

The two projects must remain separate, with research findings transferred into the main application only when reviewed and approved.

## 12. Product Goal

Build a reliable, attractive and useful tyre inspection platform that can grow from an Android MVP into a professional and consumer automotive product.

Accuracy, transparency and user safety must remain more important than adding features quickly.
